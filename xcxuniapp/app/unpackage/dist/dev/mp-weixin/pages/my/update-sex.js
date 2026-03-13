"use strict";
const common_vendor = require("../../common/vendor.js");
const stores_user = require("../../stores/user.js");
const api_user = require("../../api/user.js");
const api_base = require("../../api/base.js");
if (!Array) {
  const _easycom_uni_data_checkbox2 = common_vendor.resolveComponent("uni-data-checkbox");
  _easycom_uni_data_checkbox2();
}
const _easycom_uni_data_checkbox = () => "../../uni_modules/uni-data-checkbox/components/uni-data-checkbox/uni-data-checkbox.js";
if (!Math) {
  _easycom_uni_data_checkbox();
}
const _sfc_main = {
  __name: "update-sex",
  setup(__props) {
    const userStore = stores_user.useUserStore();
    const userForm = common_vendor.ref({
      sex: userStore.user.sex || "X"
    });
    const sexs = common_vendor.ref([]);
    common_vendor.onLoad(() => {
      api_base.baseApi.getParamListByBaseName("sex").then((res) => {
        sexs.value = res.data.map((item) => {
          return {
            text: item.paramName,
            value: item.paramValue
          };
        });
      });
    });
    const updateSex = async () => {
      let updateRes = await api_user.userApi.updateSex(userStore.user.id, userForm.value.sex);
      userStore.refresh(updateRes.data.token, updateRes.data.user);
      common_vendor.index.showToast({
        title: "性别已更新"
      });
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.o(($event) => userForm.value.sex = $event),
        b: common_vendor.p({
          localdata: sexs.value,
          modelValue: userForm.value.sex
        }),
        c: common_vendor.o(updateSex)
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/my/update-sex.js.map
