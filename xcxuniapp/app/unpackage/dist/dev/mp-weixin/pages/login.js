"use strict";
const common_vendor = require("../common/vendor.js");
const common_assets = require("../common/assets.js");
const api_user = require("../api/user.js");
const stores_user = require("../stores/user.js");
if (!Array) {
  const _easycom_uni_easyinput2 = common_vendor.resolveComponent("uni-easyinput");
  const _easycom_uni_forms_item2 = common_vendor.resolveComponent("uni-forms-item");
  const _easycom_uni_forms2 = common_vendor.resolveComponent("uni-forms");
  const _easycom_uni_icons2 = common_vendor.resolveComponent("uni-icons");
  (_easycom_uni_easyinput2 + _easycom_uni_forms_item2 + _easycom_uni_forms2 + _easycom_uni_icons2)();
}
const _easycom_uni_easyinput = () => "../uni_modules/uni-easyinput/components/uni-easyinput/uni-easyinput.js";
const _easycom_uni_forms_item = () => "../uni_modules/uni-forms/components/uni-forms-item/uni-forms-item.js";
const _easycom_uni_forms = () => "../uni_modules/uni-forms/components/uni-forms/uni-forms.js";
const _easycom_uni_icons = () => "../uni_modules/uni-icons/components/uni-icons/uni-icons.js";
if (!Math) {
  (_easycom_uni_easyinput + _easycom_uni_forms_item + _easycom_uni_forms + _easycom_uni_icons)();
}
const _sfc_main = {
  __name: "login",
  setup(__props) {
    const wxlogin = async () => {
      let { code } = await common_vendor.index.login({
        provider: "weixin"
      });
      let res = await api_user.userApi.wxlogin(code);
      await userStore.getUserInfo(res.data);
      common_vendor.index.showToast({
        title: "微信登录成功"
      });
      setTimeout(function() {
        common_vendor.index.switchTab({
          url: "/pages/index/index"
        });
      }, 1e3);
    };
    const userForm = common_vendor.ref({});
    const userFormRef = common_vendor.ref();
    let userStore = stores_user.useUserStore();
    const login = () => {
      userFormRef.value.validate().then(async (res) => {
        try {
          let loginRes = await userStore.login(userForm.value.username, userForm.value.password);
          await userStore.getUserInfo(loginRes.data);
          common_vendor.index.showToast({
            title: "登录成功"
          });
          setTimeout(function() {
            common_vendor.index.switchTab({
              url: "/pages/index/index"
            });
          }, 1e3);
        } catch (err) {
          common_vendor.index.__f__("log", "at pages/login.vue:92", "登录失败：", err);
        }
      }).catch((err) => {
        common_vendor.index.__f__("log", "at pages/login.vue:95", "表单错误信息：", err);
      });
    };
    const rules = {
      username: {
        rules: [
          {
            required: true,
            errorMessage: "请输入用户名"
          },
          {
            minLength: 3,
            maxLength: 50,
            errorMessage: "用户名长度在 {minLength} 到 {maxLength} 个字符"
          }
        ]
      },
      password: {
        rules: [
          {
            required: true,
            errorMessage: "请输入密码"
          },
          {
            minLength: 6,
            maxLength: 20,
            errorMessage: "密码长度在 {minLength} 到 {maxLength} 个字符"
          }
        ]
      }
    };
    const toReg = () => {
      common_vendor.index.navigateTo({
        url: "/pages/register/register"
      });
    };
    return (_ctx, _cache) => {
      return {
        a: common_assets._imports_0,
        b: common_vendor.o(($event) => userForm.value.username = $event),
        c: common_vendor.p({
          trim: "all",
          prefixIcon: "person",
          placeholder: "用户名",
          modelValue: userForm.value.username
        }),
        d: common_vendor.p({
          name: "username"
        }),
        e: common_vendor.o(($event) => userForm.value.password = $event),
        f: common_vendor.p({
          trim: "all",
          prefixIcon: "locked",
          type: "password",
          placeholder: "密码",
          modelValue: userForm.value.password
        }),
        g: common_vendor.p({
          name: "password"
        }),
        h: common_vendor.sr(userFormRef, "6e31f1f4-0", {
          "k": "userFormRef"
        }),
        i: common_vendor.p({
          model: userForm.value,
          rules
        }),
        j: common_vendor.o(login),
        k: common_vendor.o(toReg),
        l: common_vendor.p({
          type: "qq",
          size: "32",
          color: "white"
        }),
        m: common_vendor.p({
          type: "weixin",
          size: "32",
          color: "white"
        }),
        n: common_vendor.o(wxlogin),
        o: common_vendor.p({
          type: "weibo",
          size: "32",
          color: "white"
        })
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../.sourcemap/mp-weixin/pages/login.js.map
