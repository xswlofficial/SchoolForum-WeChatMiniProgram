# xcxspring - 校园论坛后端服务

## 项目愿景

这是一个基于Spring Boot 3.5.8开发的校园论坛后端服务，为校园论坛微信小程序提供RESTful API支持。项目采用现代化的微服务架构，集成了用户认证、文章管理、文件上传等功能模块。

## 架构总览

本项目采用Spring Boot框架，整合了多种现代技术栈，包括Spring Security、MyBatis-Plus、Redis、MinIO、JWT等，构建了一个完整的后端服务系统。

## 模块结构图

```mermaid
graph TD
    A["(根) xcxspring"] --> B["src/main/java/com/xcx"];
    B --> C["article - 文章模块"];
    B --> D["base - 基础模块"];
    B --> E["common - 通用模块"];
    B --> F["file - 文件模块"];
    B --> G["security - 安全模块"];
    B --> H["user - 用户模块"];

    click C "./src/main/java/com/xcx/article/CLAUDE.md" "查看文章模块文档"
    click D "./src/main/java/com/xcx/base/CLAUDE.md" "查看基础模块文档"
    click E "./src/main/java/com/xcx/common/CLAUDE.md" "查看通用模块文档"
    click F "./src/main/java/com/xcx/file/CLAUDE.md" "查看文件模块文档"
    click G "./src/main/java/com/xcx/security/CLAUDE.md" "查看安全模块文档"
    click H "./src/main/java/com/xcx/user/CLAUDE.md" "查看用户模块文档"
```

## 模块索引

| 模块名称 | 路径 | 主要职责 |
|---------|------|----------|
| article | src/main/java/com/xcx/article | 文章管理功能 |
| base | src/main/java/com/xcx/base | 基础实体和常量 |
| common | src/main/java/com/xcx/common | 通用工具和响应对象 |
| file | src/main/java/com/xcx/file | 文件上传与存储 |
| security | src/main/java/com/xcx/security | 安全认证与授权 |
| user | src/main/java/com/xcx/user | 用户管理功能 |

## 运行与开发

### 开发环境要求
- Java 17
- Maven 3.6+
- MySQL 8.0
- Redis
- MinIO

### 项目配置
- **服务端口**: 9999
- **框架**: Spring Boot 3.5.8
- **数据库**: MySQL
- **缓存**: Redis
- **文件存储**: MinIO
- **文档**: Swagger OpenAPI

### 启动方式
1. 配置application.yml中的数据库、Redis、MinIO等连接信息
2. 启动MySQL、Redis、MinIO服务
3. 运行XcxspringApplication.main()方法启动服务

## 测试策略

项目包含完整的用户认证流程测试，涵盖：
- 用户注册功能（用户名、密码、手机验证等）
- 用户登录功能（JWT令牌认证）
- 权限控制（角色管理和访问控制）
- 短信验证码功能
- 文件上传功能
- 文章发布功能

## 编码规范

### 控制器规范
- 使用@RestController注解
- 使用Swagger注解进行API文档说明
- 统一返回Result<T>格式
- 统一异常处理机制

### 实体类规范
- 使用Lombok注解减少样板代码
- 使用MyBatis-Plus注解映射数据库表
- 统一序列化接口实现

### 服务层规范
- 使用@Service注解
- 实现IService接口以获得MyBatis-Plus提供的通用方法
- 统一事务管理
- 遵循单一职责原则

### 安全规范
- 使用Spring Security进行认证和授权
- JWT令牌机制进行状态管理
- 密码使用BCrypt加密
- 支持角色权限控制（ADMIN/USER）

## AI 使用指引

对于AI助手，此项目的关键点是：
- 安全配置在security包中
- 用户认证通过JWT令牌和Redis缓存实现
- 文件上传使用MinIO进行分布式存储
- API文档通过Swagger自动生成
- 短信服务使用阿里云SMS
- 数据库操作使用MyBatis-Plus简化开发

## 变更记录 (Changelog)

- 2026-01-13: 初始化后端项目架构文档
- 分析完成核心模块：用户、文章、文件、安全等