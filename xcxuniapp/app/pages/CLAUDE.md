[根目录](../CLAUDE.md) > **pages**

# pages模块 - 页面路由与界面展示

## 模块职责

pages模块是整个应用的页面路由和界面展示核心，包含所有页面组件的实现。该模块实现了完整的用户交互流程，从登录注册到内容发布和用户个人中心。

## 入口与启动

模块通过pages.json进行路由配置，支持以下主要页面：
- 登录页 (pages/login.vue)
- 注册页 (pages/register/register.vue)
- 注册成功页 (pages/register/regSuccess.vue)
- 首页 (pages/index/index.vue)
- 个人中心页 (pages/my/my.vue)
- 内容发布页 (pages/article/publish.vue)
- 发布成功页 (pages/article/publishSuccess.vue)

所有页面均使用Vue 3 Composition API (script setup)开发。

## 对外接口

页面间通过uni.navigateTo、uni.switchTab等API进行跳转：

- 登录页 → 注册页：通过"新用户注册"链接跳转
- 注册页 → 注册成功页：注册完成后自动跳转
- 登录页/自动登录 → 首页：登录成功后跳转到tab页面
- 首页/个人中心 → 内容发布页：通过底部tabBar导航

## 关键依赖与配置

- **框架**: uni-app
- **UI组件库**: uni-ui (uni-forms, uni-easyinput, uni-data-checkbox, uni-icons等)
- **状态管理**: 通过useUserStore进行用户状态管理
- **样式**: SCSS预处理器

## 数据模型

### 用户注册表单数据模型
```javascript
userForm = {
  username: String,      // 用户名
  password: String,      // 密码
  password2: String,     // 确认密码
  sex: String/Number,    // 性别
  school: String/Number, // 学院
  phone: String,         // 手机号
  captcha: String,       // 验证码
  avatar: String         // 头像
}
```

### 验证规则
- 用户名: 3-50字符，需唯一性验证
- 密码: 6-20字符
- 确认密码: 与密码一致验证
- 手机号: 11位数字验证
- 验证码: 6位数字，需后端验证

## 测试与质量

注册页面包含完整的表单验证机制：
- 前端同步验证（长度、格式等）
- 后端异步验证（用户名唯一性、验证码有效性）
- 手机验证码倒计时功能
- 头像选择和上传功能

## 常见问题 (FAQ)

1. **为什么注册页要进行用户名唯一性验证？**
   - 防止重复用户名，确保用户系统的唯一性

2. **验证码功能如何实现？**
   - 前端调用API发送短信验证码
   - 设置倒计时防止重复发送
   - 提交时进行后端验证

## 相关文件清单

- `login.vue` - 登录页面，包含用户名密码输入和第三方登录
- `register/register.vue` - 注册页面，完整的表单验证和提交
- `register/regSuccess.vue` - 注册成功页面
- `index/index.vue` - 首页，当前为空页面
- `my/my.vue` - 个人中心页面，当前为空页面
- `article/publish.vue` - 内容发布页面，当前为空页面
- `article/publishSuccess.vue` - 发布成功页面，当前为空页面

## 变更记录 (Changelog)

- 2026-01-13: 完成pages模块文档
- 识别出7个主要页面组件
- 记录了表单验证机制和用户交互流程