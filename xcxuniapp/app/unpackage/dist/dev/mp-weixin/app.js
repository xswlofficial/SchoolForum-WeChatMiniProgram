"use strict";
Object.defineProperty(exports, Symbol.toStringTag, { value: "Module" });
const common_vendor = require("./common/vendor.js");
require("./utils/interceptor.js");
const utils_storage = require("./utils/storage.js");
const stores_user = require("./stores/user.js");
if (!Math) {
  "./pages/login.js";
  "./pages/register/regSuccess.js";
  "./pages/register/register.js";
  "./pages/index/index.js";
  "./pages/my/my.js";
  "./pages/article/publish.js";
  "./pages/article/publishSuccess.js";
  "./pages/article/article.js";
  "./pages/article/favorite-list.js";
  "./pages/article/my-publish.js";
  "./pages/my/my-info.js";
  "./pages/my/update-username.js";
  "./pages/my/update-avatar.js";
  "./pages/my/update-sex.js";
  "./pages/my/update-school.js";
  "./pages/my/update-phone.js";
  "./pages/article/likes-list.js";
  "./pages/article/views-list.js";
}
const _sfc_main = {
  onLaunch: async function() {
    let token = utils_storage.storage.getStorageToken();
    if (token) {
      let userStore = stores_user.useUserStore();
      await userStore.getUserInfo(token);
      common_vendor.index.showToast({
        title: "自动登录成功"
      });
      setTimeout(function() {
        common_vendor.index.switchTab({
          url: "/pages/index/index"
        });
      }, 2e3);
    }
  },
  onShow: function() {
    common_vendor.index.__f__("log", "at App.vue:26", "App Show");
  },
  onHide: function() {
    common_vendor.index.__f__("log", "at App.vue:29", "App Hide");
  }
};
function createApp() {
  const app = common_vendor.createSSRApp(_sfc_main);
  app.use(common_vendor.createPinia());
  return {
    app,
    Pinia: common_vendor.Pinia
  };
}
createApp().app.mount("#app");
exports.createApp = createApp;
//# sourceMappingURL=../.sourcemap/mp-weixin/app.js.map
