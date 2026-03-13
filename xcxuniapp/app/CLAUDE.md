# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## 项目概述

这是一个基于uni-app框架开发的校园论坛小程序项目，支持多端运行（App、H5、小程序等）。项目使用Vue 3 Composition API (script setup)进行开发。

## 项目结构

```
app/
├── pages/                    # 页面目录
│   ├── index/               # 首页
│   ├── login.vue            # 登录页
│   ├── register/            # 注册页
│   ├── article/             # 文章相关页面
│   └── my/                  # 个人中心页
├── static/                  # 静态资源目录
├── uni_modules/             # uni-app模块目录
├── unpackage/               # 打包目录
├── App.vue                  # 应用配置文件
├── main.js                  # 入口文件
├── manifest.json            # 项目配置文件
├── pages.json               # 页面路由配置文件
├── uni.scss                 # 全局样式文件
└── CLAUDE.md                # Claude Code指导文件
```

## 核心配置文件

### manifest.json
- 项目基础配置，包括appid、版本信息、各平台特定配置等
- 包含Android权限配置、小程序配置等

### pages.json
- 页面路由配置
- 包含5个主要页面：注册、登录、首页、个人中心、内容发布
- 配置了底部tabBar导航

### main.js
- 项目入口文件
- 支持Vue 2和Vue 3两种模式

## 技术栈

- **框架**: uni-app
- **语言**: Vue 3 (Composition API)
- **样式**: SCSS
- **UI库**: uni-ui组件库
- **表单验证**: uni-forms

## 开发规范

### 组件使用
- 使用uni-ui组件库提供的组件，如：
  - uni-forms: 表单组件
  - uni-easyinput: 输入框组件
  - uni-data-checkbox: 数据选择器
  - uni-notice-bar: 通知栏组件
  - uni-icons: 图标组件

### 样式规范
- 使用SCSS预处理器
- 全局样式变量定义在uni.scss中
- 颜色、间距等样式遵循uni-ui的设计规范

### 表单验证
- 使用uni-forms组件进行表单验证
- 支持同步和异步验证规则
- 包含用户名、密码、手机号、验证码等字段验证

## 页面功能

### 登录页 (pages/login.vue)
- 用户名和密码输入
- 表单验证
- 第三方登录入口（QQ、微信、微博）

### 注册页 (pages/register/register.vue)
- 昵称、用户名、密码、确认密码输入
- 性别选择
- 手机号输入和验证码获取
- 倒计时功能
- 完整的表单验证规则

### 首页 (pages/index/index.vue)
- 当前为空页面，需要进一步开发

### 个人中心页 (pages/my/my.vue)
- 当前为空页面，需要进一步开发

### 内容发布页 (pages/article/publish.vue)
- 当前为空页面，需要进一步开发

## 注意事项

1. 项目使用了uni-app的条件编译功能，支持Vue 2和Vue 3两种模式
2. 样式使用了uni-ui的SCSS变量，保持设计风格统一
3. 表单验证使用了uni-forms组件，具有较好的用户体验
4. 验证码功能实现了倒计时逻辑