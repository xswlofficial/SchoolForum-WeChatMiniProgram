package com.xcx.user.service.impl;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xcx.common.utils.AliyunSmsUtil;
import com.xcx.common.utils.JwtUtil;
import com.xcx.file.utils.MinioUtils;
import com.xcx.user.entity.User;
import com.xcx.user.mapper.UserMapper;
import com.xcx.user.service.IUserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import java.util.concurrent.TimeUnit;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author xswl
 * @since 12:21:40
 */
@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements IUserService {

    @Autowired
    private AliyunSmsUtil aliyunSmsUtil;
    @Autowired
    private RedisTemplate redisTemplate;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @Override
    public Integer countUserByName(String username) {
        return this.baseMapper.countUserByName(username);
    }

    private String getCapthcaKey(String phone, String code) {
        return "captcha:" + phone + "-" + code;
    }

    @Override
    public void sendSms(String phone) {
        //生成6位随机数
        Random random = new Random();
        String code = String.format("%06d", random.nextInt(1000000));
        //发送
        //aliyunSmsUtil.sendSms(phone, code);
        log.debug("-------------> 发送验证码：" + code);
        //存入Redis
        redisTemplate.opsForValue().set(getCapthcaKey(phone,code),phone,5, TimeUnit.MINUTES);
    }

    @Override
    public boolean checkSmsCode(String phone, String code) {
        String key = getCapthcaKey(phone,code);
        Object obj = redisTemplate.opsForValue().get(key);
        return obj != null;
    }

    @Override
    public void regUser(User user) {
        //密码加密
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        save(user);
    }

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public User getUserInfo(String token) {
        try {
            return jwtUtil.parseJwt(token, User.class);
        } catch (Exception e) {
            log.error(e.getMessage());
            return null;
        }
    }

    @Autowired
    private MinioUtils minioUtils;

    /**
     * 构建用户响应数据
     * @param userId 用户ID
     * @return 包含token和用户信息的Map
     */
    private Map<String, Object> buildUserData(Integer userId) {
        User user = getById(userId);
        user.setAvatarUrl(minioUtils.getUrl(user.getAvatar()));
        String jwt = jwtUtil.createJwt(user);

        Map<String, Object> data = new HashMap<>();
        data.put("token", jwt);
        data.put("user", user);

        return data;
    }

    @Override
    public Map<String, Object> updateUserAvatar(Integer userId, String avatar) {
        baseMapper.updateUserAvatar(userId, avatar);

        return buildUserData(userId);
    }

    @Override
    public Map<String, Object> updateUsername(Integer userId, String username) {
        baseMapper.updateUsername(userId, username);

        return buildUserData(userId);
    }

    @Override
    public Map<String, Object> updateSex(Integer userId, String sex) {
        baseMapper.updateSex(userId, sex);

        return buildUserData(userId);
    }

    @Override
    public Map<String, Object> updateSchool(Integer userId, String school) {
        baseMapper.updateSchool(userId, school);

        return buildUserData(userId);
    }

    @Override
    public Map<String, Object> updatePhone(Integer userId, String phone) {
        baseMapper.updatePhone(userId, phone);

        return buildUserData(userId);
    }

    @Value("${my.weixin.appid}")
    private String appid;

    @Value("${my.weixin.secret}")
    private String secret;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public String wxlogin(String jscode) {
        // 微信接口url
        String url = "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code"
                .formatted(appid,secret,jscode);
        // 调用微信接口，换取openid
        String result = restTemplate.getForObject(url, String.class);
        HashMap resultMap = JSON.parseObject(result, HashMap.class);
        log.debug("-----> 微信登录：{}", resultMap);

        //获取openid
        String openid = (String) resultMap.get("openid");
        //判断openid是否注册
        User user = baseMapper.getUserByOpenid(openid);

        if (user == null) {
            // 注册
            user = new User();
            String name = "wx_" + (UUID.randomUUID().toString().replaceAll("-", "")).substring(22);
            user.setUsername(name);
            user.setType("USER");
            user.setSex("X");
            user.setOpenid(openid);
            user.setAvatar("/static/icon/avatar.png");
            this.save(user);
        }
        user.setAvatarUrl(minioUtils.getUrl(user.getAvatar()));

        return jwtUtil.createJwt(user);
    }
}
