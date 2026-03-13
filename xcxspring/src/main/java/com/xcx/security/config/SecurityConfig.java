package com.xcx.security.config;

import com.xcx.security.filter.JsonUsernamePasswordAuthenticationFilter;
import com.xcx.security.filter.JwtAuthenticationFilter;
import com.xcx.security.handler.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

    @Autowired
    private MyLogoutSuccessHandler myLogoutSuccessHandler;

    @Autowired
    private MyAuthenticationEntryPoint authenticationEntryPoint;

    @Autowired
    private JwtAuthenticationFilter jwtAuthenticationFilter;

    @Autowired
    private MyAccessDeniedHandler accessDeniedHandler;

    @Bean
    SecurityFilterChain SecurityFilterChain(HttpSecurity http) throws Exception {
        //放行部分请求
        http.authorizeHttpRequests(request -> {
            request.requestMatchers("/user/login","/user/wxlogin",
                            "/user/info",
                            "/user/logout",
                            "/user/reg",
                            "/swagger-ui/**",
                            "/swagger-resources/**",
                            "/v3/**",
                            "/user/count/**",
                            "/base/**",
                            "/file/upload",
                            "/user/sms/**").anonymous()
                    .anyRequest().authenticated();
        });
        //登录请求url
        /*http.formLogin(form -> {
            form.loginProcessingUrl("/user/login")
                    .successHandler(new AuthenticationSuccessHandler() {
                        @Override
                        public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
                            response.getWriter().write("login success");
                        }
                    });
        });*/
        //前后端分离session调整
        http.sessionManagement(session -> {
            session.sessionCreationPolicy(SessionCreationPolicy.STATELESS);
        });
        //关闭csrf
        http.csrf(AbstractHttpConfigurer::disable);

        //注销
        http.logout(logout -> {
            logout.logoutUrl("/user/logout").
                    logoutSuccessHandler(myLogoutSuccessHandler);
        });

        http.exceptionHandling(exception -> {
            exception.authenticationEntryPoint(authenticationEntryPoint)//未登录处理
                    .accessDeniedHandler(accessDeniedHandler);//权限不足处理
        });

        //注册JsonUsernamePasswordAuthenticationFilter
        http.addFilterAt(jsonUsernamePasswordAuthenticationFilter(), UsernamePasswordAuthenticationFilter.class);

        //注册JwtAuthenticationFilter
        http.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Autowired
    private AuthenticationConfiguration authenticationConfiguration;

    @Autowired
    private MyAuthenticationSuccessHandler myAuthenticationSuccessHandler;

    @Autowired
    private MyAuthenticationFailureHandler myAuthenticationFailureHandler;

    public JsonUsernamePasswordAuthenticationFilter jsonUsernamePasswordAuthenticationFilter() throws Exception {
        JsonUsernamePasswordAuthenticationFilter filter = new JsonUsernamePasswordAuthenticationFilter();
        filter.setAuthenticationManager(authenticationConfiguration.getAuthenticationManager());
        filter.setFilterProcessesUrl("/user/login");
        filter.setAuthenticationSuccessHandler(myAuthenticationSuccessHandler); //认证成功
        filter.setAuthenticationFailureHandler(myAuthenticationFailureHandler); //认证失败
        return filter;
    }
}
