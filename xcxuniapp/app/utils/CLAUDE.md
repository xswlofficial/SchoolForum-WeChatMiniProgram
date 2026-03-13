[根目录](../CLAUDE.md) > **utils**

# utils模块 - 通用工具函数

## 模块职责

utils模块提供项目中通用的工具函数，包括网络请求、本地存储、请求拦截等功能。这些工具函数为整个项目提供了基础支撑能力。

## 入口与启动

模块包含以下工具文件：
- `request.js` - 统一的网络请求处理
- `storage.js` - 本地存储管理
- `interceptor.js` - 请求拦截器配置

## 对外接口

### request.js - 网络请求工具
- `request(option)` - 统一的API请求方法
  - 参数: {url, data, header, method}
  - 返回: Promise对象

### storage.js - 本地存储工具
- `setStorageToken(token)` - 设置token到本地存储
- `getStorageToken()` - 从本地存储获取token
- `removeStorageToken()` - 从本地存储移除token

### interceptor.js - 请求拦截器
- 配置所有请求自动携带Authorization header

## 关键依赖与配置

- **网络请求**: 基于uni.request API
- **本地存储**: 基于uni.setStorageSync/uni.getStorageSync API
- **请求拦截**: 基于uni.addInterceptor API
- **配置**: 依赖于config/config.js中的API基地址

## 数据模型

### 请求配置对象
```javascript
{
  url: String,           // 请求地址（相对路径）
  method: String,        // 请求方法，默认'GET'
  data: Object,          // 请求参数
  header: Object         // 请求头
}
```

### 存储键值
- **token键名**: "Authorization"
- **token格式**: "Bearer " + token

## 测试与质量

- 网络请求具备完善的错误处理机制
- 包含超时、网络错误等异常情况处理
- 统一的错误提示机制
- 请求拦截器确保请求头正确携带认证信息

## 常见问题 (FAQ)

1. **为什么要在请求拦截器中添加Authorization？**
   - 确保所有API请求都自动携带认证信息
   - 简化业务代码，无需在每个请求中手动添加

2. **token是如何存储和管理的？**
   - 使用uni-app的同步存储API
   - 格式为"Bearer " + 实际token值
   - 包含设置、获取、删除三种操作

3. **网络请求错误如何处理？**
   - 自动显示用户友好的错误提示
   - 区分不同类型的错误（超时、网络问题等）
   - 返回Promise便于业务层处理

## 相关文件清单

- `request.js` - 网络请求工具，包含成功/失败处理逻辑
- `storage.js` - 本地存储工具，专门处理token的存取
- `interceptor.js` - 请求拦截器，统一添加认证头信息

## 变更记录 (Changelog)

- 2026-01-13: 完成utils模块文档
- 记录了三个核心工具的功能和接口
- 分析了数据模型和错误处理机制