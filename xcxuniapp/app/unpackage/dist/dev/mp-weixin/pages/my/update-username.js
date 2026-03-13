"use strict";
const common_vendor = require("../../common/vendor.js");
const stores_user = require("../../stores/user.js");
const api_user = require("../../api/user.js");
const _sfc_main = {
  __name: "update-username",
  setup(__props) {
    const userStore = stores_user.useUserStore();
    const username = common_vendor.ref("");
    username.value = userStore.user.username;
    const isDisable = common_vendor.ref(true);
    common_vendor.watch(username, (value) => {
      if (value == userStore.user.username || value.length <= 2) {
        isDisable.value = true;
      } else {
        isDisable.value = false;
      }
    });
    const updateUsername = async () => {
      let updateRes = await api_user.userApi.updateUsername(userStore.user.id, username.value);
      userStore.refresh(updateRes.data.token, updateRes.data.user);
      common_vendor.index.showToast({
        title: "名称已更新"
      });
    };
    return (_ctx, _cache) => {
      return {
        a: username.value,
        b: common_vendor.o(($event) => username.value = $event.detail.value),
        c: common_vendor.o(updateUsername),
        d: isDisable.value
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/my/update-username.js.map
