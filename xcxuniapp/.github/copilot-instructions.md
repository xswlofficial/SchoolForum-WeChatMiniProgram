# Copilot instructions for this repo

Purpose: give short, actionable guidance so an AI coding agent can be immediately productive in this uni-app project.

Key facts (big picture)
- Framework: uni-app (Vue 3 supported; code contains conditionals for Vue2/Vue3). See `app/main.js` for conditional compilation (#ifdef VUE3/#ifndef VUE3).
- UI: uses `uni-ui` components (in `app/uni_modules/`) via uni-app easycom → components usually used without explicit imports.
- Pages & routing: defined in `app/pages.json` (tabBar and page order live here).
- Platform configs: `app/manifest.json` (mp-weixin appid, Android/iOS config).

Network & API patterns (critical)
- Central request helper: `app/utils/request.js` wraps `uni.request` and returns a Promise.
  - Success = `res.data.code == 20000` → resolved value is `res.data`.
  - On non-20000, it shows a toast with `res.data.message` (or `未知错误`) then rejects after a short timeout.
  - On network failure, it maps `err.errMsg` to friendly messages and rejects with an Error.
- Base URL: `app/config/config.js` exposes `apiBaseUrl` (default: `http://localhost:9999`). Update this for different backends or environments.
- API modules: put API wrappers in `app/api/*.js` (examples: `user.js`, `base.js`, `file.js`). Prefer adding new endpoints there instead of scattering `uni.request` across pages.
  - Example: `user.sendSms(phone)` → `return request({ url: `/user/sms/${phone}` })`.
- File uploads: `app/api/file.js` uses `uni.uploadFile` with endpoint `${config.apiBaseUrl}/file/upload` (pattern differs from `request` helper).

Conventions & idioms to follow
- Response shape: controllers expect `{ code, data, message }` and treat `20000` as success; code should use `res.data` when handling results.
- UI components: use `uni-forms` + `uni-easyinput` for forms/validation — check `pages/register/register.vue` for a pattern (countdown captcha, async validator usage).
- Use `app/api/*` functions in pages (e.g., `pages/register/register.vue` calls `baseApi.getParamListByBaseName('sex')`).
- Avoid direct synchronous access to promise `result` (see uniCloud notes in vendor files); always await Promises.
- Use uni-app cross-platform conditional comments (`#ifdef`, `#ifndef`) when implementing platform-specific logic.

Developer workflows & environment tips
- Recommended dev tool: HBuilderX (project contains uni_modules and expects HBuilderX >= 3.1.0 in some components). The repo uses uni-app build system / HBuilderX run flow.
- To test against the backend: run the backend locally and set `app/config/config.js` `apiBaseUrl` to your backend URL (default `http://localhost:9999`).
- For WeChat mini-program testing ensure the dev machine and device are on the same LAN when using HBuilderX remote debug.

Files to inspect first when asked to make changes
- `app/utils/request.js` — central to network behavior and error messages.
- `app/config/config.js` — where to change the base API URL.
- `app/api/*.js` — add/expand REST wrappers here.
- `app/pages.json`, `app/manifest.json` — routing and platform configuration.
- `app/pages/**` — page-level implementation and examples (forms, component usage).
- `app/CLAUDE.md` — higher-level project notes and additional context.

Quick examples (copyable)
- Add a new API method (pattern):
  ```js
  // app/api/myApi.js
  import request from '@/utils/request'
  export default {
    getThings(params) {
      return request({ url: '/my/things', data: params })
    }
  }
  ```
- Handle API response in a page:
  ```js
  import myApi from '@/api/myApi'
  const res = await myApi.getThings({ page: 1 })
  // res.data contains the useful payload (success path only when code==20000)
  ```

What not to do
- Do not assume every backend returns HTTP 200 for application errors—check `res.data.code` (project uses `20000` success code).
- Don’t change `uni.request` globally without updating `app/utils/request.js` and validating all API call sites.

If something's missing
- Ask for project-specific dev steps (CI, how backend is started, env files). This repo lacks a top-level `package.json` with dev scripts — typical local flow is using HBuilderX and the `app` folder as the project root.

If you want, I can: add common snippets, expand a checklist for PRs, or include commands for local backend startup if you provide backend run instructions.

---
Source of this advice: repository files (`app/CLAUDE.md`, `app/utils/request.js`, `app/api/*.js`, `app/pages.json`, `app/manifest.json`).