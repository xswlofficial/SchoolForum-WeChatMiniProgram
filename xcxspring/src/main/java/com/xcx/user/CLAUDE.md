# 用户模块 (user)

## 模块概述

用户模块是校园论坛后端服务的核心模块之一，负责用户注册、登录、认证、权限管理等功能。该模块整合了Spring Security、JWT、Redis等技术，提供了完整的用户管理系统。

## 模块结构

```
src/main/java/com/xcx/user/
├── controller/      # 用户控制器
│   └── UserController.java
├── entity/          # 用户实体类
│   └── User.java
├── mapper/          # 用户数据访问层
│   └── UserMapper.java
├── service/         # 用户业务逻辑层
│   ├── IUserService.java
│   └── impl/
│       └── UserServiceImpl.java
└── vo/              # 用户视图对象
    └── LoginVO.java
```

## 核心功能

### 1. 用户注册与登录
- 用户注册(regUser): 处理新用户注册请求，包含用户名唯一性校验
- 用户登录(login): 实现用户认证和JWT令牌生成
- 获取用户信息(getUserInfo): 通过JWT令牌获取当前用户信息

### 2. 验证码管理
- 发送短信验证码(sendSms): 通过阿里云SMS服务发送验证码
- 验证短信验证码(checkSmsCode): 校验用户输入的验证码
- 验证码存储在Redis中，有效时间为5分钟

### 3. 用户信息管理
- 查询所有用户(getAll): 仅管理员可访问
- 用户名唯一性校验(countUserByName): 防止用户名重复
- 用户信息更新和维护

## 接口契约

### UserController接口列表
- `GET /user/all` - 查询所有用户（管理员权限）
- `GET /user/count/{username}` - 检查用户名是否被使用
- `GET /user/sms/{phone}` - 发送短信验证码
- `GET /user/sms/check` - 验证短信验证码
- `POST /user/reg` - 用户注册
- `GET /user/info` - 获取用户信息

## 数据模型

### User实体
- id: 用户ID（自增主键）
- type: 用户类型（ADMIN-管理员，USER-普通用户）
- username: 用户名
- password: 加密后的密码
- school: 学校（昵称字段）
- sex: 性别
- phone: 手机号码
- expireDate: 到期日
- level: 用户等级
- fcd: 创建时间
- lud: 最后更新时间
- avatar: 头像地址
- openid: 微信用户OpenID

## 安全机制

### 认证方式
- JWT令牌认证：登录成功后返回JWT令牌
- 密码加密：使用BCryptPasswordEncoder加密存储
- 会话管理：基于JWT的无状态会话

### 授权控制
- 角色权限：支持ADMIN和USER两种角色
- 方法级安全：使用@Secured注解控制方法访问权限
- URL安全：通过SecurityConfig配置URL访问规则

## 依赖关系

- com.xcx.common: 使用通用常量、响应对象和JWT工具
- com.xcx.security: 依赖安全配置和过滤器
- org.springframework.security: 使用密码加密和安全功能
- org.springframework.data.redis: 使用Redis存储验证码
- com.baomidou.mybatisplus: 使用MyBatis-Plus进行数据库操作

## 关键配置

- 密码加密：使用BCrypt算法，默认强度为10
- JWT配置：有效期60分钟，密钥存储在配置文件中
- 验证码：6位数字，有效期5分钟

## 使用场景

1. 新用户注册：先通过验证码校验手机号，再完成注册
2. 用户登录：用户名/密码验证，成功后返回JWT令牌
3. 用户信息查询：通过JWT令牌解析用户信息
4. 权限验证：区分普通用户和管理员权限

## 注意事项

- 用户密码必须经过BCrypt加密后存储
- JWT令牌需要在请求头Authorization中传递
- 敏感操作如查询所有用户需要管理员权限
- 验证码防止暴力破解，需合理控制发送频率