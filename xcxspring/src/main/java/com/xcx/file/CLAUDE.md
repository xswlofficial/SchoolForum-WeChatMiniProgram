# 文件模块 (file)

## 模块概述

文件模块是校园论坛后端服务的文件管理核心，负责处理用户上传的各类文件（如头像、文章配图等）。该模块使用MinIO作为分布式对象存储系统，提供了可靠的文件上传、存储、访问功能。

## 模块结构

```
src/main/java/com/xcx/file/
├── controller/      # 文件控制器
│   └── FileController.java
├── utils/          # 文件工具类
│   └── MinioUtils.java
└── vo/             # 文件相关视图对象
    └── UploadVO.java
```

## 核心功能

### 1. 文件上传
- 上传文件(upload): 处理multipart/form-data格式的文件上传请求
- 文件验证: 检查文件是否为空或过大
- 文件存储: 将文件保存到MinIO对象存储中
- 唯一命名: 生成唯一文件名防止冲突

### 2. 文件访问
- 生成访问URL(getUrl): 为存储的文件生成可访问的临时URL
- 访问控制: 支持公开访问和私有访问控制
- URL时效性: 生成有时效性的访问链接

### 3. 文件管理
- 文件元数据: 存储文件大小、类型等信息
- 文件分类: 按照不同类别组织文件存储
- 存储路径管理: 组织文件在MinIO中的存储路径

## 接口契约

### FileController接口列表
- `POST /file/upload` (consumes = "multipart/form-data") - 文件上传
- `GET /file/file/{fileName}` - 获取文件访问URL

## 配置参数

### MinIO配置 (application.yml)
- endpoint: MinIO服务地址 (默认: 192.168.1.9)
- port: MinIO服务端口 (默认: 9000)
- accessKey: 访问密钥 (默认: minioadmin)
- secretKey: 密钥 (默认: minioadmin)
- secure: 是否启用HTTPS (默认: false)
- bucketName: 存储桶名称 (默认: "xcx")
- expiry: 文件URL有效时间 (默认: 8小时)

## 文件上传流程

1. 客户端发起multipart/form-data请求到/file/upload
2. Controller接收MultipartFile对象
3. 验证文件非空且大小合适
4. 调用MinioUtils.upload方法上传文件
5. 返回上传结果（包含文件名、URL等信息）
6. 客户端收到响应并处理结果

## 存储策略

### 文件命名
- 使用UUID生成唯一文件名
- 保留原始文件扩展名
- 按日期或类别组织存储路径

### 存储桶管理
- 使用预定义的bucketName
- 合理组织文件目录结构
- 定期清理过期或无用文件

## 安全考虑

### 访问控制
- 限制上传文件类型
- 验证文件内容安全性
- 控制文件访问权限

### 防护措施
- 文件大小限制
- 上传频率限制
- 恶意文件检测

## 错误处理

### 上传错误
- 文件为空: 返回FAIL_FILE_UPLOAD_NULL错误
- 上传异常: 返回FAIL_FILE_UPLOAD_ERROR错误
- 存储异常: 记录日志并返回适当错误信息

### 访问错误
- 文件不存在: 返回适当的HTTP状态码
- 访问超时: 提示用户重新获取访问链接

## 依赖关系

- com.xcx.common: 使用通用响应对象和错误常量
- io.minio: MinIO客户端库，用于对象存储操作
- org.springframework.web.multipart: 处理multipart文件上传
- org.slf4j: 日志记录

## 性能优化

- 上传进度监控: 可扩展支持大文件上传进度显示
- 并发上传: 支持多个文件并发上传
- CDN集成: 可与CDN服务集成提高访问速度

## 扩展性

- 多存储后端: 可扩展支持其他对象存储服务(AWS S3、阿里云OSS等)
- 文件处理: 可扩展支持图片压缩、格式转换等功能
- 文件检索: 可扩展支持文件搜索和标签功能

## 使用示例

```java
// 前端调用示例
// 上传文件
POST /file/upload
Content-Type: multipart/form-data
Body: file=<file_data>

// 获取文件URL
GET /file/file/<fileName>
```

## 监控与维护

- 存储空间监控: 定期检查MinIO存储空间使用情况
- 上传成功率: 监控文件上传成功率和失败率
- 访问统计: 统计文件访问频率和流量使用