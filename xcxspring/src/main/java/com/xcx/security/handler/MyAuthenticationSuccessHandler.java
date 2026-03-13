package com.xcx.security.handler;

import com.alibaba.fastjson2.JSON;
import com.xcx.common.utils.JwtUtil;
import com.xcx.common.vo.Result;
import com.xcx.file.utils.MinioUtils;
import com.xcx.security.entity.SecurityUser;
import com.xcx.user.entity.User;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class MyAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    private final JwtUtil jwtUtil;

    public MyAuthenticationSuccessHandler(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Autowired
    private MinioUtils minioUtils;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        //获取登录的用户对象
        SecurityUser securityUser = (SecurityUser) authentication.getPrincipal();

        //通过jwt创建token
        User user = securityUser.getUser();
        user.setAvatarUrl(minioUtils.getUrl(user.getAvatar()));
        String token = jwtUtil.createJwt(user);

        //返回result
        Result<Object> result = Result.success(token,"登录成功");

        response.setContentType("application/json;charset=utf-8");
        response.getWriter().write(JSON.toJSONString(result));
    }
}
