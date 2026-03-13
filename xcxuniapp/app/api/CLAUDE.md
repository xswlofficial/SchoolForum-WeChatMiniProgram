[根目录](../CLAUDE.md) > **api**

# api模块 - 后端接口封装

## 模块职责

api模块负责封装与后端服务器的所有API通信，提供统一的接口调用方法。该模块抽象了HTTP请求细节，简化了业务层的数据交互操作。

## 入口与启动

模块通过各个独立的JS文件导出特定功能的API集合：
- `user.js` - 用户相关接口
- `article.js` - 文章相关接口
- `base.js` - 基础数据接口
- `file.js` - 文件上传接口

所有API调用均通过统一的request工具类进行处理。

## 对外接口

### 用户接口 (user.js)
- `countUserByName(username)` - 统计用户名数量（用于唯一性验证）
- `sendSms(phone)` - 发送短信验证码
- `checkSmsCode(phone, code)` - 验证短信验证码
- `regUser(user)` - 用户注册
- `login(user)` - 用户登录
- `getUserInfo(token)` - 获取用户信息
- `logout()` - 用户退出

### 文章接口 (article.js)
- `addArticle(article)` - 添加文章

### 基础数据接口 (base.js)
- `getParamListByBaseName(baseName)` - 获取基础参数列表

### 文件接口 (file.js)
- `uploadFile(tempfile)` - 上传文件

## 关键依赖与配置

- **请求工具**: 依赖于utils/request.js
- **配置**: 依赖于config/config.js中的API基地址
- **协议**: RESTful API协议
- **返回格式**: 统一为 {code, data, msg} 格式

## 数据模型

### API请求结构
```javascript
{
  url: String,           // 请求路径
  method: String,        // 请求方法，默认'GET'
  data: Object,          // 请求数据
  header: Object         // 请求头
}
```

### API响应结构
```javascript
{
  code: Number,          // 状态码，20000表示成功
  data: Any,             // 响应数据
  msg: String            // 状态消息
}
```

## 测试与质量

所有API接口均包含：
- 统一的错误处理机制
- Promise异步处理
- 成功/失败回调处理
- 错误信息的用户友好提示

## 常见问题 (FAQ)

1. **API响应码20000代表什么？**
   - 20000表示请求成功，非20000表示发生错误

2. **如何处理API请求失败？**
   - request工具类会自动处理错误并显示toast提示
   - 业务代码中可通过Promise的catch方法捕获错误

3. **文件上传是如何实现的？**
   - 使用uni.uploadFile API实现文件上传
   - 返回上传后的文件信息

## 相关文件清单

- `user.js` - 用户相关API，包含登录、注册、验证等功能
- `article.js` - 文章相关API，目前只有添加文章功能
- `base.js` - 基础数据API，用于获取参数列表
- `file.js` - 文件上传API，处理头像等图片上传

## 变更记录 (Changelog)

- 2026-01-13: 完成api模块文档
- 记录了四个API子模块及其接口功能
- 分析了请求和响应数据模型