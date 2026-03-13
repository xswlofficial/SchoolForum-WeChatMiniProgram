package com.xcx.user.service;

import com.xcx.user.entity.User;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.Map;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author xswl
 * @since 12:21:40
 */
public interface IUserService extends IService<User> {

    Integer countUserByName(String username);

    void sendSms(String phone);

    boolean checkSmsCode(String phone, String code);

    void regUser(User user);

    User getUserInfo(String token);

    Map<String, Object> updateUserAvatar(Integer userId, String avatar);

    Map<String, Object> updateUsername(Integer userId, String username);

    Map<String, Object> updateSex(Integer userId, String sex);

    Map<String, Object> updateSchool(Integer userId, String school);

    Map<String, Object> updatePhone(Integer userId, String phone);

    String wxlogin(String jscode);
}
