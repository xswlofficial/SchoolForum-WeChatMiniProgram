[根目录](../CLAUDE.md) > **stores**

# stores模块 - 应用状态管理

## 模块职责

stores模块使用Pinia进行应用状态管理，主要负责用户认证相关的状态管理，包括用户信息、认证令牌(token)等全局状态的存储和管理。

## 入口与启动

模块通过user.js文件导出用户状态管理store，使用Vue 3的Composition API风格定义store。

## 对外接口

### useUserStore - 用户状态管理Store
- `user` - 响应式用户对象
- `token` - 响应式认证令牌
- `login(username, password)` - 登录方法，返回Promise
- `getUserInfo(token)` - 获取用户信息方法，返回Promise
- `logout()` - 退出登录方法，返回Promise

## 关键依赖与配置

- **状态管理**: Pinia (Vue官方推荐的状态管理库)
- **持久化**: 依赖于utils/storage.js进行token持久化
- **API调用**: 依赖于api/user.js进行后端交互
- **框架**: Vue 3 Composition API

## 数据模型

### 用户状态对象
```javascript
{
  user: Object,          // 当前登录用户信息
  token: String          // 认证令牌
}
```

### 用户信息对象 (user)
从后端获取的用户详细信息，结构取决于后端API返回

## 测试与质量

- 使用响应式状态管理，确保UI与数据同步
- 包含完整的登录/登出流程处理
- 自动持久化token到本地存储
- 错误处理和状态重置机制

## 常见问题 (FAQ)

1. **为什么需要状态管理？**
   - 在多页面间共享用户认证状态
   - 保持用户登录状态的一致性
   - 实现自动登录功能

2. **token是如何持久化的？**
   - 登录成功后调用storage.setStorageToken存储
   - 退出时调用storage.removeStorageToken清除
   - 应用启动时自动从存储中恢复

3. **如何确保状态的一致性？**
   - 使用Pinia的响应式机制
   - 在关键操作后同步更新状态
   - 错误情况下重置状态

## 相关文件清单

- `user.js` - 用户状态管理，包含登录、登出、获取用户信息等功能

## 变更记录 (Changelog)

- 2026-01-13: 完成stores模块文档
- 记录了用户状态管理的功能和接口
- 分析了状态持久化机制