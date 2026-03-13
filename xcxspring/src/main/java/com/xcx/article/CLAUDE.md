# 文章模块 (article)

## 模块概述

文章模块是校园论坛后端服务的内容管理核心，负责处理用户发布的文章、帖子等内容。该模块提供了文章的创建、管理功能，支持用户在校园论坛中分享信息和交流。

## 模块结构

```
src/main/java/com/xcx/article/
├── controller/      # 文章控制器
│   ├── ArticleController.java
│   └── CommentController.java
├── entity/          # 文章实体类
│   ├── Article.java
│   └── Comment.java
├── mapper/          # 文章数据访问层
│   ├── ArticleMapper.java
│   └── CommentMapper.java
└── service/         # 文章业务逻辑层
    ├── IArticleService.java
    ├── ICommentService.java
    ├── impl/
    │   ├── ArticleServiceImpl.java
    │   └── CommentServiceImpl.java
    └── dto/         # 数据传输对象
        └── ArticleDTO.java
```

## 核心功能

### 1. 文章管理
- 发布文章(addArticle): 用户发布新文章，自动关联作者信息
- 文章查询: 支持按不同条件查询文章列表
- 文章更新: 更新文章内容和状态
- 文章删除: 删除文章及其相关内容

### 2. 评论管理
- 添加评论: 用户对文章进行评论
- 评论回复: 支持对评论的回复功能
- 评论查询: 查询文章下的评论列表
- 评论管理: 评论审核、删除等管理功能

### 3. 内容审核
- 内容过滤: 对发布内容进行基本的内容过滤
- 评论审核: 管理员对评论内容进行审核
- 违规处理: 对违规内容进行处理

## 接口契约

### ArticleController接口列表
- `POST /article` - 发布文章
- `GET /article/{id}` - 获取文章详情
- `GET /article/list` - 获取文章列表
- `PUT /article/{id}` - 更新文章
- `DELETE /article/{id}` - 删除文章

### CommentController接口列表
- `POST /comment` - 添加评论
- `GET /comment/article/{articleId}` - 获取文章评论列表
- `DELETE /comment/{id}` - 删除评论

## 数据模型

### Article实体
- id: 文章ID（自增主键）
- authorId: 作者ID
- authorName: 作者姓名
- avatar: 作者头像
- title: 文章标题
- content: 文章内容
- category: 文章分类
- tags: 标签（JSON格式）
- status: 文章状态
- viewCount: 浏览次数
- likeCount: 点赞数
- commentCount: 评论数
- publishDate: 发布时间
- updateDate: 更新时间

### Comment实体
- id: 评论ID（自增主键）
- articleId: 文章ID
- userId: 评论用户ID
- userName: 评论用户名
- content: 评论内容
- parentId: 父评论ID（支持嵌套评论）
- status: 评论状态
- createTime: 创建时间

## 业务逻辑

### 文章发布流程
1. 用户发起发布请求，携带文章内容
2. 通过JWT解析获取当前用户信息
3. 自动填充作者相关信息（ID、姓名、头像等）
4. 保存文章到数据库
5. 更新用户发布统计信息
6. 返回发布的文章信息

### 权限控制
- 文章发布: 需要登录用户权限
- 文章编辑: 仅文章作者或管理员可编辑
- 文章删除: 仅文章作者或管理员可删除
- 评论管理: 支持用户评论和管理员审核

## 集成点

- 用户模块: 通过JWT令牌获取当前用户信息
- 安全模块: 依赖安全过滤器进行权限验证
- 通用模块: 使用统一的响应格式和常量
- 文件模块: 支持文章中插入图片等媒体文件

## 数据访问

### MyBatis-Plus集成
- 使用BaseMapper提供基础CRUD操作
- 自定义查询方法满足特定业务需求
- 分页查询支持
- 条件构造器灵活查询

### 数据表设计
- 使用逻辑删除而非物理删除
- 时间戳自动填充
- 乐观锁支持并发控制

## 性能优化

### 分页查询
- 支持大数据量的分页查询
- 缓存热门文章
- 索引优化

### 内容处理
- 文章内容摘要生成
- 标签提取和管理
- 搜索功能支持

## 安全考虑

### 内容安全
- XSS防护: 对文章内容进行HTML转义
- SQL注入防护: 使用预编译语句和参数化查询
- 内容审核: 防止违规内容发布

### 权限安全
- 访问控制: 确保用户只能操作自己的内容
- 数据验证: 对输入内容进行严格的验证

## 扩展性

- 搜索功能: 可扩展集成全文搜索引擎
- 推荐系统: 可扩展文章推荐功能
- 多媒体支持: 可扩展视频、音频等富媒体内容
- 社交功能: 可扩展点赞、收藏、转发等社交功能

## 错误处理

- 输入验证错误: 验证文章标题、内容等必填项
- 权限错误: 检查用户是否有发布、编辑权限
- 数据库错误: 处理数据库操作异常

## 依赖关系

- com.xcx.user: 获取当前用户信息
- com.xcx.common: 使用通用响应对象和常量
- com.xcx.security: 依赖安全认证机制
- com.baomidou.mybatisplus: 使用ORM框架功能
- org.springframework.beans: 依赖注入和Bean管理