package com.xcx.security.filter;

import com.xcx.common.utils.JwtUtil;
import com.xcx.security.entity.SecurityUser;
import com.xcx.user.entity.User;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@Slf4j
public class JwtAuthenticationFilter extends OncePerRequestFilter {
    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        //放行部分请求
        String uri = request.getRequestURI();
        if (!uri.endsWith("/user/login")
                && !uri.contains("/user/wxlogin")
                && !uri.contains("/user/info")
                && !uri.endsWith("/user/logout")
                && !uri.endsWith("/user/reg")
                && !uri.endsWith("/file/upload")
                && !uri.contains("/base")
                && !uri.contains("/user/count")
                && !uri.contains("/user/sms")
                && !uri.contains("/swagger")
                && !uri.contains("/v3")
                && !uri.contains("/favicon.ico")
        ) {
            log.debug("---------> jwt认证开始......" + uri);
            //获取jwt并解析
            String token = request.getHeader("Authorization");
            if(StringUtils.hasLength(token)){
                User user = null;
                try {
                    user = jwtUtil.parseJwt(token, User.class);
                    if (user != null) {
                        //jwt有效，告诉security这是有效请求
                        SecurityUser securityUser = new SecurityUser(user);
                        SecurityContextHolder.getContext().setAuthentication(
                                new UsernamePasswordAuthenticationToken(securityUser, null, securityUser.getAuthorities())
                        );
                        log.debug("---------> jwt认证通过......" + uri);
                    }
                } catch (Exception e) {
                    log.error("---------> jwt认证失败......" + uri);
                }
            }
        }
        filterChain.doFilter(request, response);
    }
}
