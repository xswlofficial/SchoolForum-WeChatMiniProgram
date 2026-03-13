# 通用模块 (common)

## 模块概述

通用模块是校园论坛后端服务的基础支撑模块，提供了跨模块共享的工具类、常量定义、响应对象等通用功能。该模块为整个项目提供了一致的基础设施支持。

## 模块结构

```
src/main/java/com/xcx/common/
├── constant/        # 常量定义
│   └── ResultConstant.java
├── utils/          # 工具类
│   ├── AliyunSmsUtil.java
│   ├── JwtUtil.java
│   └── RegexUtils.java
└── vo/             # 视图对象
    └── Result.java
```

## 核心功能

### 1. 统一响应处理
- Result: 统一API响应格式，包含状态码、消息和数据
- ResultConstant: 定义系统中使用的所有响应状态码和消息

### 2. 工具类
- JwtUtil: JWT令牌的生成、验证和解析
- AliyunSmsUtil: 阿里云短信服务的封装
- RegexUtils: 正则表达式相关的工具方法

### 3. 常量管理
- 响应状态码: 定义成功、失败、错误等各类状态码
- 错误消息: 统一错误提示信息
- 业务常量: 系统中使用的各种业务常量

## 主要组件

### Result响应对象
```java
public class Result<T> {
    private Integer code;    // 响应状态码
    private String msg;      // 响应消息
    private T data;         // 响应数据
}
```

### ResultConstant常量定义
- SUCCESS: 操作成功
- FAIL: 操作失败
- FAIL_NO_LOGIN: 未登录
- FAIL_NOT_FOUND: 资源未找到
- FAIL_FILE_UPLOAD_NULL: 文件上传为空
- FAIL_FILE_UPLOAD_ERROR: 文件上传错误

### JwtUtil工具类
- createJwt: 创建JWT令牌
- validJwt: 验证JWT令牌有效性
- parseJwt: 解析JWT令牌内容

### AliyunSmsUtil工具类
- sendSms: 发送短信验证码
- 短信服务配置管理

### RegexUtils工具类
- 手机号验证
- 邮箱验证
- 密码强度验证

## 设计原则

### 统一性
- 统一的API响应格式
- 统一的状态码定义
- 统一的错误处理机制

### 可复用性
- 无状态的工具方法
- 独立的常量定义
- 通用的数据结构

### 易维护性
- 清晰的常量命名
- 详细的文档注释
- 简洁的工具方法

## 使用方式

### 统一响应
```java
// 成功响应
return Result.success(data);

// 失败响应
return Result.fail(ResultConstant.FAIL.getCode(), "错误信息");

// 自定义消息
return Result.success(data, "自定义成功消息");
```

### 工具类使用
```java
// JWT操作
String token = jwtUtil.createJwt(userData);
User user = jwtUtil.parseJwt(token, User.class);

// 短信操作
aliyunSmsUtil.sendSms(phone, code);

// 验证操作
boolean isValid = RegexUtils.isPhoneValid(phone);
```

## 扩展性

### 响应格式扩展
- 支持自定义响应字段
- 支持分页响应对象
- 支持批量操作响应

### 工具类扩展
- 可添加新的工具方法
- 可扩展现有的工具类功能
- 支持第三方服务集成

### 常量管理
- 可添加新的状态码
- 支持国际化消息
- 支持动态常量配置

## 最佳实践

1. **响应处理**: 所有API接口应返回Result<T>格式
2. **异常处理**: 优先使用ResultConstant中的标准错误码
3. **工具复用**: 优先使用现有工具类，避免重复造轮子
4. **常量使用**: 使用统一的常量定义，避免硬编码

## 依赖关系

- com.fasterxml.jackson.core: JSON序列化支持
- io.jsonwebtoken: JWT令牌支持
- com.aliyun: 阿里云SDK支持
- org.springframework: Spring框架支持

## 注意事项

- 工具类应保持无状态设计
- 常量命名遵循大写下划线风格
- 工具方法应做好异常处理
- 避免在工具类中引入过多外部依赖