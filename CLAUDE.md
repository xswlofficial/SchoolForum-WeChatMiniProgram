# xcxProject - 校园论坛全栈应用

## 项目愿景

这是一个基于uni-app框架开发的校园论坛微信小程序，采用前后端分离架构，旨在为校园用户提供便捷的信息交流平台。前端使用uni-app框架支持多端运行（App、H5、小程序等），后端使用Spring Boot提供RESTful API服务，具备完整的用户注册登录、内容发布等功能。

## 架构总览

本项目采用前后端分离架构：
- **前端**: uni-app框架结合Vue 3 Composition API开发，使用Pinia状态管理
- **后端**: Spring Boot 3.5.8 + MyBatis-Plus + Spring Security开发
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **文件存储**: MinIO
- **认证**: JWT + Redis
- **文档**: Swagger OpenAPI

## 模块结构图

```mermaid
graph TD
    A["(根) xcxProject"] --> B["xcxuniapp/app - 前端模块"];
    A --> C["xcxspring - 后端模块"];

    B --> D["pages - 页面模块"];
    B --> E["api - API模块"];
    B --> F["utils - 工具模块"];
    B --> G["stores - 状态管理模块"];
    B --> H["config - 配置模块"];
    B --> I["uni_modules - UI组件模块"];
    B --> J["static - 静态资源模块"];

    C --> K["user - 用户模块"];
    C --> L["article - 文章模块"];
    C --> M["file - 文件模块"];
    C --> N["security - 安全模块"];
    C --> O["common - 通用模块"];
    C --> P["base - 基础模块"];

    click B "./xcxuniapp/app/CLAUDE.md" "查看前端项目文档"
    click C "./xcxspring/CLAUDE.md" "查看后端项目文档"
    click D "./xcxuniapp/app/pages/CLAUDE.md" "查看页面模块文档"
    click E "./xcxuniapp/app/api/CLAUDE.md" "查看API模块文档"
    click F "./xcxuniapp/app/utils/CLAUDE.md" "查看工具模块文档"
    click G "./xcxuniapp/app/stores/CLAUDE.md" "查看状态管理模块文档"
    click H "./xcxuniapp/app/config/CLAUDE.md" "查看配置模块文档"
    click K "./xcxspring/src/main/java/com/xcx/user/CLAUDE.md" "查看用户模块文档"
    click L "./xcxspring/src/main/java/com/xcx/article/CLAUDE.md" "查看文章模块文档"
    click M "./xcxspring/src/main/java/com/xcx/file/CLAUDE.md" "查看文件模块文档"
    click N "./xcxspring/src/main/java/com/xcx/security/CLAUDE.md" "查看安全模块文档"
    click O "./xcxspring/src/main/java/com/xcx/common/CLAUDE.md" "查看通用模块文档"
    click P "./xcxspring/src/main/java/com/xcx/base/CLAUDE.md" "查看基础模块文档"
```

## 模块索引

| 模块名称 | 路径 | 主要职责 |
|---------|------|----------|
| xcxuniapp | xcxuniapp/app | 前端微信小程序 |
| xcxspring | xcxspring | 后端Spring Boot服务 |
| pages | xcxuniapp/app/pages | 前端页面路由与界面展示 |
| api | xcxuniapp/app/api | 前端API接口封装 |
| utils | xcxuniapp/app/utils | 前端通用工具函数 |
| stores | xcxuniapp/app/stores | 前端应用状态管理 |
| config | xcxuniapp/app/config | 前端项目配置 |
| user | xcxspring/src/main/java/com/xcx/user | 后端用户管理 |
| article | xcxspring/src/main/java/com/xcx/article | 后端文章管理 |
| file | xcxspring/src/main/java/com/xcx/file | 后端文件上传与存储 |
| security | xcxspring/src/main/java/com/xcx/security | 后端安全认证与授权 |
| common | xcxspring/src/main/java/com/xcx/common | 后端通用工具与常量 |
| base | xcxspring/src/main/java/com/xcx/base | 后端基础实体与配置 |

## 运行与开发

### 开发环境要求
- **后端**: Java 17, Maven 3.6+, MySQL 8.0, Redis, MinIO
- **前端**: Node.js, HBuilderX 或 VSCode, 微信开发者工具

### 项目配置
- **后端服务**: http://localhost:9999
- **前端框架**: uni-app + Vue 3 + Pinia
- **后端框架**: Spring Boot 3.5.8 + MyBatis-Plus + Spring Security
- **UI库**: uni-ui (前端), Swagger (API文档)

### 启动方式
1. 启动后端服务:
   - 配置application.yml中的数据库、Redis、MinIO等连接信息
   - 启动MySQL、Redis、MinIO服务
   - 运行XcxspringApplication.main()方法启动后端服务
2. 启动前端应用:
   - 安装HBuilderX或配置uni-app开发环境
   - 运行项目至微信小程序平台
   - 确保API基地址配置为 http://localhost:9999

## 测试策略

项目包含完整的用户认证和内容管理流程测试，涵盖：
- 用户注册功能（用户名、密码、手机验证等）
- 用户登录功能（JWT令牌认证）
- 权限控制（角色管理和访问控制）
- 短信验证码功能
- 文件上传功能
- 文章发布功能
- 表单验证（同步和异步验证）
- 自动登录机制

## 编码规范

### 前端Vue组件规范
- 使用Vue 3 Composition API (script setup)
- 统一使用uni-ui组件库
- 采用SCSS预处理器
- 遵循uni-app条件编译规范

### 前端API调用规范
- 所有请求通过统一的request工具类
- 自动携带Authorization header
- 统一错误处理机制
- 返回格式统一为 {code, data, msg}

### 前端状态管理规范
- 使用Pinia进行状态管理
- 用户信息和token统一管理
- 自动持久化存储

### 后端Java规范
- 使用Spring Boot + Spring Security
- RESTful API设计风格
- 统一响应格式Result<T>
- 统一日志记录
- 统一异常处理

### 后端安全规范
- JWT令牌认证机制
- BCrypt密码加密
- 输入验证和防护
- SQL注入防护

## AI 使用指引

对于AI助手，此项目的关键点是：
- **前端**: 页面路由配置在pages.json中，用户认证流程通过Pinia状态管理和localStorage
- **后端**: 安全配置在security包中，用户认证通过JWT令牌和Redis缓存实现
- **集成**: 前后端通过RESTful API进行数据交互
- **部署**: 支持前后端分离部署，注意跨域配置
- **扩展**: 模块化设计便于功能扩展

## 项目亮点

### 前后端完整全栈项目
- 前端采用 uni-app + Vue 3 + Pinia，实现多端运行（微信小程序、H5、App）
- 后端采用 Spring Boot 3.5.8 + MyBatis-Plus + Spring Security
- 前后端完全分离，通过 RESTful API 通信

### 完善的用户认证系统
- JWT 令牌认证，支持 Token 续期
- 短信验证码登录（阿里云短信服务）
- 密码 BCrypt 加密存储
- Token 存储于 Redis，支持手动登出和自动刷新

### 完整的文章功能
- 文章发布、查看、点赞、收藏
- 文章评论功能
- 富文本内容支持
- 用户文章管理

### 文件存储方案
- MinIO 对象存储
- 头像上传、文章图片上传
- 统一的文件管理接口

### 安全防护
- Spring Security 权限控制
- 接口防刷机制
- SQL 注入防护
- 统一异常处理

### 工程化实践
- Swagger API 文档
- 统一响应格式 Result<T>
- 前后端参数校验
- 模块化代码结构

## 变更记录 (Changelog)

- 2026-03-04: 更新项目文档，添加项目亮点
- 2026-01-13: 更新为全栈项目架构文档，分析完成后端模块
- 2026-01-13: 初始化项目架构文档，分析完成前端核心模块
- 完善模块结构图和模块索引