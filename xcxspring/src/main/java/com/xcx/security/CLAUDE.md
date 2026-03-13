# 安全模块 (security)

## 模块概述

安全模块是校园论坛后端服务的安全控制核心，负责用户认证、授权、会话管理等功能。该模块基于Spring Security框架，结合JWT令牌实现了无状态的安全机制，适用于前后端分离的架构。

## 模块结构

```
src/main/java/com/xcx/security/
├── config/          # 安全配置
│   └── SecurityConfig.java
├── filter/          # 安全过滤器
│   ├── JsonUsernamePasswordAuthenticationFilter.java
│   └── JwtAuthenticationFilter.java
└── handler/         # 安全处理程序
    ├── MyAccessDeniedHandler.java
    ├── MyAuthenticationEntryPoint.java
    ├── MyAuthenticationFailureHandler.java
    ├── MyAuthenticationSuccessHandler.java
    └── MyLogoutSuccessHandler.java
```

## 核心功能

### 1. 认证过滤器
- JsonUsernamePasswordAuthenticationFilter: 处理JSON格式的登录请求
- JwtAuthenticationFilter: 验证JWT令牌的有效性并设置安全上下文

### 2. 安全配置
- URL访问控制: 配置哪些URL需要认证、哪些可以匿名访问
- 会话管理: 设置为无状态会话(STATELESS)，适合前后端分离
- 异常处理: 统一处理未认证和权限不足的情况

### 3. 认证处理
- 成功处理: 登录成功后的处理逻辑
- 失败处理: 登录失败后的处理逻辑
- 登出处理: 用户登出后的处理逻辑
- 未认证处理: 访问受保护资源时未认证的处理

## 安全机制

### JWT令牌机制
- 令牌生成: 登录成功后生成JWT令牌
- 令牌验证: 每次请求验证JWT令牌有效性
- 令牌解析: 从JWT中解析用户信息

### 权限控制
- 角色基础授权: 基于ROLE_ADMIN等角色的访问控制
- 方法级安全: 使用@Secured注解控制方法访问权限
- URL级安全: 通过配置控制URL访问权限

### 会话管理
- 无状态会话: 不在服务器端存储会话信息
- 令牌续期: 通过JWT令牌维持用户会话
- 令牌失效: 支持令牌手动失效机制

## 配置要点

### 放行规则
以下URL可以匿名访问：
- `/user/login` - 用户登录
- `/user/info` - 获取用户信息
- `/user/logout` - 用户登出
- `/user/reg` - 用户注册
- `/swagger-ui/**`, `/v3/**` - API文档
- `/user/count/**` - 用户名检查
- `/base/**` - 基础数据
- `/file/upload` - 文件上传
- `/user/sms/**` - 短信验证码

### 安全过滤器链
1. JwtAuthenticationFilter - JWT令牌验证
2. JsonUsernamePasswordAuthenticationFilter - 登录认证
3. 其他Spring Security默认过滤器

## 异常处理

### 未认证处理 (MyAuthenticationEntryPoint)
- 返回401未授权状态码
- 统一错误响应格式

### 权限不足处理 (MyAccessDeniedHandler)
- 返回403禁止访问状态码
- 统一错误响应格式

### 认证成功/失败处理
- 成功：返回JWT令牌和其他用户信息
- 失败：返回错误信息和失败原因

## 依赖关系

- com.xcx.common: 使用通用响应对象和常量
- com.xcx.user: 与用户模块交互进行认证
- com.xcx.common.utils.JwtUtil: 使用JWT工具进行令牌操作
- org.springframework.security: 依赖Spring Security核心功能

## 集成点

- 与用户模块集成: 通过用户服务进行身份验证
- 与JWT工具集成: 生成和验证JWT令牌
- 与Redis集成: 存储和验证令牌状态（如果需要）
- 与控制器集成: 通过注解控制访问权限

## 安全最佳实践

1. 密码安全: 使用BCryptPasswordEncoder加密密码
2. 令牌安全: JWT使用强密钥，设置合理的过期时间
3. 传输安全: 生产环境应使用HTTPS协议
4. 输入验证: 对所有输入进行验证和清理
5. 日志安全: 不在日志中记录敏感信息