"use strict";
const common_vendor = require("../../common/vendor.js");
const stores_user = require("../../stores/user.js");
const api_user = require("../../api/user.js");
if (!Array) {
  const _easycom_uni_easyinput2 = common_vendor.resolveComponent("uni-easyinput");
  _easycom_uni_easyinput2();
}
const _easycom_uni_easyinput = () => "../../uni_modules/uni-easyinput/components/uni-easyinput/uni-easyinput.js";
if (!Math) {
  _easycom_uni_easyinput();
}
const _sfc_main = {
  __name: "update-phone",
  setup(__props) {
    const userStore = stores_user.useUserStore();
    const userForm = common_vendor.ref({
      phone: "",
      captcha: ""
    });
    const isCountdown = common_vendor.ref(false);
    const ttl = common_vendor.ref(60);
    let countdownId = "";
    const getCaptcha = () => {
      if (!userForm.value.phone) {
        common_vendor.index.showToast({
          icon: "none",
          title: "请先输入新电话号码"
        });
        return;
      }
      const phoneRule = /^1[3-9]\d{9}$/;
      if (!phoneRule.test(userForm.value.phone)) {
        common_vendor.index.showToast({
          icon: "none",
          title: "请输入正确的电话号码"
        });
        return;
      }
      api_user.userApi.sendSms(userForm.value.phone).then((res) => {
        isCountdown.value = true;
        countdownId = setInterval(() => {
          ttl.value--;
        }, 1e3);
        common_vendor.index.showToast({
          title: "验证码已发送"
        });
      });
    };
    common_vendor.watch(ttl, (value) => {
      if (value <= 0) {
        clearInterval(countdownId);
        isCountdown.value = false;
        ttl.value = 60;
      }
    });
    const updatePhone = async () => {
      if (!userForm.value.phone || !userForm.value.captcha) {
        common_vendor.index.showToast({
          icon: "none",
          title: "请填写完整信息"
        });
        return;
      }
      const phoneRule = /^1[3-9]\d{9}$/;
      if (!phoneRule.test(userForm.value.phone)) {
        common_vendor.index.showToast({
          icon: "none",
          title: "请输入正确的电话号码"
        });
        return;
      }
      let checkRes = await api_user.userApi.checkSmsCode(userForm.value.phone, userForm.value.captcha);
      if (!checkRes.data) {
        common_vendor.index.showToast({
          icon: "none",
          title: "验证码错误"
        });
        return;
      }
      let updateRes = await api_user.userApi.updatePhone(userStore.user.id, userForm.value.phone);
      userStore.refresh(updateRes.data.token, updateRes.data.user);
      common_vendor.index.showToast({
        title: "电话已更新"
      });
      common_vendor.index.navigateBack();
    };
    return (_ctx, _cache) => {
      return common_vendor.e({
        a: common_vendor.t(common_vendor.unref(userStore).user.phone || "未设置"),
        b: common_vendor.o(($event) => userForm.value.phone = $event),
        c: common_vendor.p({
          placeholder: "请输入新电话号码",
          modelValue: userForm.value.phone
        }),
        d: common_vendor.o(($event) => userForm.value.captcha = $event),
        e: common_vendor.p({
          placeholder: "请输入验证码",
          modelValue: userForm.value.captcha
        }),
        f: !isCountdown.value
      }, !isCountdown.value ? {} : {
        g: common_vendor.t(ttl.value)
      }, {
        h: isCountdown.value,
        i: common_vendor.o(getCaptcha),
        j: common_vendor.o(updatePhone)
      });
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/my/update-phone.js.map
