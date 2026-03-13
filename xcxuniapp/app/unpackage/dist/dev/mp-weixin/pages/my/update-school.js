"use strict";
const common_vendor = require("../../common/vendor.js");
const stores_user = require("../../stores/user.js");
const api_user = require("../../api/user.js");
const api_base = require("../../api/base.js");
if (!Array) {
  const _easycom_uni_data_select2 = common_vendor.resolveComponent("uni-data-select");
  _easycom_uni_data_select2();
}
const _easycom_uni_data_select = () => "../../uni_modules/uni-data-select/components/uni-data-select/uni-data-select.js";
if (!Math) {
  _easycom_uni_data_select();
}
const _sfc_main = {
  __name: "update-school",
  setup(__props) {
    const userStore = stores_user.useUserStore();
    const userForm = common_vendor.ref({
      school: userStore.user.school || "0"
    });
    const schools = common_vendor.ref([]);
    common_vendor.onLoad(() => {
      api_base.baseApi.getParamListByBaseName("school").then((res) => {
        schools.value = res.data.map((item) => {
          return {
            text: item.paramName,
            value: item.paramValue
          };
        });
      });
    });
    const updateSchool = async () => {
      let updateRes = await api_user.userApi.updateSchool(userStore.user.id, userForm.value.school);
      userStore.refresh(updateRes.data.token, updateRes.data.user);
      common_vendor.index.showToast({
        title: "学院已更新"
      });
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.o(($event) => userForm.value.school = $event),
        b: common_vendor.p({
          localdata: schools.value,
          placeholder: "请选择学院",
          modelValue: userForm.value.school
        }),
        c: common_vendor.o(updateSchool)
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/my/update-school.js.map
