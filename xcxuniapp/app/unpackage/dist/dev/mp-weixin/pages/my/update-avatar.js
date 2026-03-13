"use strict";
const common_vendor = require("../../common/vendor.js");
const stores_user = require("../../stores/user.js");
const api_file = require("../../api/file.js");
const api_user = require("../../api/user.js");
const _sfc_main = {
  __name: "update-avatar",
  setup(__props) {
    const userStore = stores_user.useUserStore();
    const { user } = common_vendor.storeToRefs(userStore);
    const updateAvatar = async (e) => {
      let res = await api_file.fileApi.uploadFile(e.detail.avatarUrl);
      let updateRes = await api_user.userApi.updateUserAvatar(user.value.id, res.data.fileName);
      userStore.refresh(updateRes.data.token, updateRes.data.user);
      common_vendor.index.showToast({
        title: "头像已更新"
      });
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.unref(user).avatarUrl,
        b: common_vendor.o(updateAvatar)
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/my/update-avatar.js.map
