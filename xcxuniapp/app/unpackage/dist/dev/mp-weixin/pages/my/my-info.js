"use strict";
const common_vendor = require("../../common/vendor.js");
const stores_user = require("../../stores/user.js");
if (!Array) {
  const _easycom_uni_icons2 = common_vendor.resolveComponent("uni-icons");
  _easycom_uni_icons2();
}
const _easycom_uni_icons = () => "../../uni_modules/uni-icons/components/uni-icons/uni-icons.js";
if (!Math) {
  _easycom_uni_icons();
}
const _sfc_main = {
  __name: "my-info",
  setup(__props) {
    const userStore = stores_user.useUserStore();
    const {
      user
    } = common_vendor.storeToRefs(userStore);
    const updateUsername = () => {
      common_vendor.index.navigateTo({
        url: "/pages/my/update-username"
      });
    };
    const updateAvatar = () => {
      common_vendor.index.navigateTo({
        url: "/pages/my/update-avatar"
      });
    };
    const updateSex = () => {
      common_vendor.index.navigateTo({
        url: "/pages/my/update-sex"
      });
    };
    const updateSchool = () => {
      common_vendor.index.navigateTo({
        url: "/pages/my/update-school"
      });
    };
    const updatePhone = () => {
      common_vendor.index.navigateTo({
        url: "/pages/my/update-phone"
      });
    };
    let sex = common_vendor.computed(() => {
      if (user.value.sex == "M") {
        return "男";
      } else if (user.value.sex == "F") {
        return "女";
      } else {
        return "保密";
      }
    });
    let school = common_vendor.computed(() => {
      switch (user.value.school) {
        case "0":
          return "计算机学院";
        case "1":
          return "信息学院";
        case "2":
          return "工业自动化学院";
        case "3":
          return "商学院";
        case "4":
          return "会计与金融学院";
        case "5":
          return "民商法律学院";
        case "6":
          return "外国语学院";
        case "7":
          return "设计与艺术学院";
        case "8":
          return "数理与土木工程学院";
        case "9":
          return "材料与环境学院";
        case "10":
          return "航空学院";
        case "11":
          return "布莱恩特学院";
        case "12":
          return "中美国际学院";
      }
    });
    return (_ctx, _cache) => {
      return {
        a: common_vendor.unref(user).avatarUrl,
        b: common_vendor.p({
          type: "right",
          color: "gray",
          size: "16"
        }),
        c: common_vendor.o(updateAvatar),
        d: common_vendor.t(common_vendor.unref(user).username),
        e: common_vendor.p({
          type: "right",
          color: "gray",
          size: "16"
        }),
        f: common_vendor.o(updateUsername),
        g: common_vendor.t(common_vendor.unref(user).level),
        h: common_vendor.p({
          type: "right",
          color: "white",
          size: "16"
        }),
        i: common_vendor.t(common_vendor.unref(sex)),
        j: common_vendor.p({
          type: "right",
          color: "gray",
          size: "16"
        }),
        k: common_vendor.o(updateSex),
        l: common_vendor.t(common_vendor.unref(school)),
        m: common_vendor.p({
          type: "right",
          color: "gray",
          size: "16"
        }),
        n: common_vendor.o(updateSchool),
        o: common_vendor.t(common_vendor.unref(user).phone),
        p: common_vendor.p({
          type: "right",
          color: "gray",
          size: "16"
        }),
        q: common_vendor.o(updatePhone)
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/my/my-info.js.map
