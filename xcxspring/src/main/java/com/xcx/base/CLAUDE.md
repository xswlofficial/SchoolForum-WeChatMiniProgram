# 基础模块 (base)

## 模块概述

基础模块是校园论坛后端服务的基础数据和公共组件模块，提供了系统运行所需的基础实体类、枚举类型、基础配置等。该模块为整个项目提供了数据模型的基础支撑。

## 模块结构

```
src/main/java/com/xcx/base/
├── entity/          # 基础实体类
│   └── BaseEntity.java
├── enums/          # 枚举类型
│   └── StatusEnum.java
├── config/         # 基础配置
│   └── CorsConfig.java
└── constant/       # 基础常量
    └── RegexPatterns.java
```

## 核心功能

### 1. 基础实体
- BaseEntity: 所有实体类的基类，包含创建时间和更新时间字段
- 自动时间戳: 支持自动填充创建时间和更新时间

### 2. 枚举类型
- StatusEnum: 定义系统中常用的状态枚举
- 统一状态管理: 为业务状态提供标准化的枚举定义

### 3. 基础配置
- CorsConfig: 跨域资源共享配置，允许前端应用访问后端API
- 安全配置: 提供基础的安全相关配置

### 4. 常量定义
- 正则表达式: 定义常用的正则表达式模式
- 业务常量: 系统中使用的基础常量

## 主要组件

### BaseEntity基类
```java
public abstract class BaseEntity {
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;     // 创建时间

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;     // 更新时间
}
```

### 状态枚举 (StatusEnum)
- ENABLE: 启用状态
- DISABLE: 禁用状态
- PENDING: 待处理状态
- APPROVED: 已批准状态
- REJECTED: 已拒绝状态

### 跨域配置 (CorsConfig)
- 允许所有来源: 支持前端应用的跨域请求
- 支持凭证: 允许携带认证信息
- 支持常用HTTP方法: GET、POST、PUT、DELETE等

### 正则表达式模式 (RegexPatterns)
- 手机号格式: 验证中国大陆手机号格式
- 邮箱格式: 验证邮箱地址格式
- 密码格式: 验证密码强度要求

## 设计原则

### 继承机制
- 实体类继承: 所有业务实体继承BaseEntity
- 自动填充: 时间字段自动填充，无需手动设置
- 统一规范: 提供统一的基类结构

### 类型安全
- 枚举使用: 用枚举替代魔法字符串
- 类型约束: 提供编译时类型检查
- 值验证: 枚举值固定，避免无效值

### 配置集中
- 跨域配置: 集中管理跨域访问规则
- 安全设置: 统一的安全配置
- 性能优化: 优化跨域请求性能

## 使用方式

### 实体类继承
```java
@Data
@TableName("m_user")
public class User extends BaseEntity {  // 继承BaseEntity
    // 业务字段
    private String username;
    private String password;
    // ...
}
```

### 枚举使用
```java
// 在实体类中使用状态枚举
private StatusEnum status = StatusEnum.PENDING;

// 状态判断
if (status == StatusEnum.APPROVED) {
    // 处理已批准状态
}
```

### 正则表达式使用
```java
// 验证手机号
Pattern phonePattern = Pattern.compile(RegexPatterns.PHONE_REGEX);
boolean isValid = phonePattern.matcher(phone).matches();
```

## 扩展性

### 基类扩展
- 可扩展BaseEntity添加更多公共字段
- 支持软删除字段
- 支持版本控制字段

### 枚举扩展
- 可添加新的状态枚举值
- 支持多级状态管理
- 支持状态流转定义

### 配置扩展
- 可扩展跨域配置支持更细粒度控制
- 支持环境相关配置
- 支持动态配置更新

## 最佳实践

1. **实体继承**: 所有实体类应继承BaseEntity以获得自动时间戳功能
2. **枚举使用**: 用枚举替代状态字符串，提高类型安全性
3. **配置管理**: 将配置集中管理，便于维护和修改
4. **常量定义**: 使用预定义的正则表达式模式，避免重复定义

## 依赖关系

- com.baomidou.mybatisplus: 使用MyBatis-Plus的自动填充功能
- org.springframework.web: 跨域配置依赖Web模块
- org.springframework.context: 配置类需要Spring容器支持
- java.util.regex: 正则表达式支持

## 注意事项

- BaseEntity不能直接实例化
- 枚举值应具有明确的业务含义
- 跨域配置应根据实际部署环境调整
- 基础模块不应引入业务逻辑相关的依赖