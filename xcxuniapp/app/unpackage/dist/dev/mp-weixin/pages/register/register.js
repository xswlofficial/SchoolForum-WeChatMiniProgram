"use strict";
const common_vendor = require("../../common/vendor.js");
const api_base = require("../../api/base.js");
const api_file = require("../../api/file.js");
const api_user = require("../../api/user.js");
if (!Array) {
  const _easycom_uni_notice_bar2 = common_vendor.resolveComponent("uni-notice-bar");
  const _easycom_uni_forms_item2 = common_vendor.resolveComponent("uni-forms-item");
  const _easycom_uni_easyinput2 = common_vendor.resolveComponent("uni-easyinput");
  const _easycom_uni_data_checkbox2 = common_vendor.resolveComponent("uni-data-checkbox");
  const _easycom_uni_data_select2 = common_vendor.resolveComponent("uni-data-select");
  const _easycom_uni_forms2 = common_vendor.resolveComponent("uni-forms");
  (_easycom_uni_notice_bar2 + _easycom_uni_forms_item2 + _easycom_uni_easyinput2 + _easycom_uni_data_checkbox2 + _easycom_uni_data_select2 + _easycom_uni_forms2)();
}
const _easycom_uni_notice_bar = () => "../../uni_modules/uni-notice-bar/components/uni-notice-bar/uni-notice-bar.js";
const _easycom_uni_forms_item = () => "../../uni_modules/uni-forms/components/uni-forms-item/uni-forms-item.js";
const _easycom_uni_easyinput = () => "../../uni_modules/uni-easyinput/components/uni-easyinput/uni-easyinput.js";
const _easycom_uni_data_checkbox = () => "../../uni_modules/uni-data-checkbox/components/uni-data-checkbox/uni-data-checkbox.js";
const _easycom_uni_data_select = () => "../../uni_modules/uni-data-select/components/uni-data-select/uni-data-select.js";
const _easycom_uni_forms = () => "../../uni_modules/uni-forms/components/uni-forms/uni-forms.js";
if (!Math) {
  (_easycom_uni_notice_bar + _easycom_uni_forms_item + _easycom_uni_easyinput + _easycom_uni_data_checkbox + _easycom_uni_data_select + _easycom_uni_forms)();
}
const _sfc_main = {
  __name: "register",
  setup(__props) {
    common_vendor.onLoad(() => {
      api_base.baseApi.getParamListByBaseName("sex").then((res) => {
        sexs.value = res.data.map((item) => {
          return {
            text: item.paramName,
            value: item.paramValue
          };
        });
      });
      api_base.baseApi.getParamListByBaseName("school").then((res) => {
        school.value = res.data.map((item) => {
          return {
            text: item.paramName,
            value: item.paramValue
          };
        });
      });
    });
    const sexs = common_vendor.ref([]);
    const school = common_vendor.ref([]);
    const avatar = common_vendor.ref("/static/icon/avatar.png");
    const chooseavatar = (e) => {
      api_file.fileApi.uploadFile(e.detail.avatarUrl).then((res) => {
        avatar.value = e.detail.avatarUrl;
        userForm.value.avatar = res.data.fileName;
        common_vendor.index.__f__("log", "at pages/register/register.vue:90", userForm.value);
      });
    };
    const isCountdown = common_vendor.ref(false);
    const ttl = common_vendor.ref(60);
    let countdownId = "";
    const getCaptcha = () => {
      if (userForm.value.phone == null || userForm.value.phone == void 0) {
        common_vendor.index.showToast({
          icon: "none",
          title: "请先输入手机号码"
        });
        return false;
      }
      api_user.userApi.sendSms(userForm.value.phone).then((res) => {
        isCountdown.value = true;
        countdownId = setInterval(() => {
          ttl.value--;
        }, 1e3);
      });
    };
    common_vendor.watch(ttl, (value) => {
      if (value <= 0) {
        clearInterval(countdownId);
        isCountdown.value = false;
        ttl.value = 60;
      }
    });
    const userFormRef = common_vendor.ref();
    const reg = () => {
      userFormRef.value.validate().then((res) => {
        common_vendor.index.hideLoading();
        common_vendor.index.__f__("log", "at pages/register/register.vue:133", "验证通过：", res);
        userForm.value.type = "1";
        api_user.userApi.regUser(userForm.value).then((regRes) => {
          common_vendor.index.navigateTo({
            url: "/pages/register/regSuccess"
          });
        });
      }).catch((err) => {
        common_vendor.index.hideLoading();
        common_vendor.index.__f__("log", "at pages/register/register.vue:142", "表单错误信息：", err);
      });
    };
    const notice = common_vendor.ref("欢迎您注册使用本校园论坛小程序！");
    const userForm = common_vendor.ref({});
    const rules = {
      school: {
        rules: [{
          required: true,
          errorMessage: "请选择学院"
        }]
      },
      username: {
        rules: [
          {
            required: true,
            errorMessage: "请输入昵称"
          },
          {
            minLength: 3,
            maxLength: 50,
            errorMessage: "昵称长度在 {minLength} 到 {maxLength} 个字符"
          },
          {
            validateFunction: (rule, value, data, callback) => {
              return new Promise((resolve, reject) => {
                api_user.userApi.countUserByName(value).then((res) => {
                  if (res.data > 0) {
                    reject(new Error("用户名已被占用"));
                  }
                  resolve();
                });
              });
            }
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
      },
      password2: {
        rules: [
          {
            required: true,
            errorMessage: "请再次输入密码"
          },
          {
            minLength: 6,
            maxLength: 20,
            errorMessage: "密码长度在 {minLength} 到 {maxLength} 个字符"
          },
          {
            validateFunction: function(rule, value, data, callback) {
              if (value != data.password) {
                callback("两次密码输入不一致");
              }
              return true;
            }
          }
        ]
      },
      sex: {
        rules: [{
          required: true,
          errorMessage: "请选中性别"
        }]
      },
      phone: {
        rules: [
          {
            required: true,
            errorMessage: "请输入手机号"
          },
          {
            minLength: 11,
            maxLength: 11,
            errorMessage: "手机号码长度为11个字符"
          },
          {
            validateFunction: function(rule, value, data, callback) {
              let phoneRule = /^1[3-9]\d{9}$/;
              if (!phoneRule.test(value)) {
                callback("手机号输入有误");
              }
              return true;
            }
          }
        ]
      },
      captcha: {
        rules: [
          {
            required: true,
            errorMessage: "请输入验证码"
          },
          {
            minLength: 6,
            maxLength: 6,
            errorMessage: "密码长度为6个字符"
          },
          {
            validateFunction: (rule, value, data, callback) => {
              return new Promise((resolve, reject) => {
                api_user.userApi.checkSmsCode(data.phone, value).then((res) => {
                  if (!res.data) {
                    reject(new Error("无效验证码"));
                  }
                  resolve();
                });
              });
            }
          }
        ]
      }
    };
    return (_ctx, _cache) => {
      return common_vendor.e({
        a: common_vendor.p({
          scrollable: true,
          showIcon: true,
          text: notice.value
        }),
        b: avatar.value,
        c: common_vendor.o(chooseavatar),
        d: common_vendor.p({
          label: "头像"
        }),
        e: common_vendor.o(($event) => userForm.value.username = $event),
        f: common_vendor.p({
          placeholder: "请输入用户名",
          modelValue: userForm.value.username
        }),
        g: common_vendor.p({
          label: "用户名",
          name: "username",
          required: true
        }),
        h: common_vendor.o(($event) => userForm.value.password = $event),
        i: common_vendor.p({
          type: "password",
          placeholder: "6~20位密码",
          modelValue: userForm.value.password
        }),
        j: common_vendor.p({
          label: "密码",
          name: "password",
          required: true
        }),
        k: common_vendor.o(($event) => userForm.value.password2 = $event),
        l: common_vendor.p({
          type: "password",
          placeholder: "确保与上面输入一致",
          modelValue: userForm.value.password2
        }),
        m: common_vendor.p({
          label: "确认密码",
          name: "password2",
          required: true
        }),
        n: common_vendor.o(($event) => userForm.value.sex = $event),
        o: common_vendor.p({
          localdata: sexs.value,
          modelValue: userForm.value.sex
        }),
        p: common_vendor.p({
          label: "性别",
          name: "sex",
          required: true
        }),
        q: common_vendor.o(($event) => userForm.value.school = $event),
        r: common_vendor.p({
          localdata: school.value,
          placeholder: "请选择学院",
          modelValue: userForm.value.school
        }),
        s: common_vendor.p({
          label: "学院",
          name: "school",
          required: true
        }),
        t: common_vendor.o(($event) => userForm.value.phone = $event),
        v: common_vendor.p({
          placeholder: "请输入手机号码",
          modelValue: userForm.value.phone
        }),
        w: common_vendor.p({
          label: "手机号码",
          name: "phone",
          required: true
        }),
        x: common_vendor.o(($event) => userForm.value.captcha = $event),
        y: common_vendor.p({
          placeholder: "验证码",
          modelValue: userForm.value.captcha
        }),
        z: !isCountdown.value
      }, !isCountdown.value ? {} : {
        A: common_vendor.t(ttl.value)
      }, {
        B: isCountdown.value,
        C: common_vendor.o(getCaptcha),
        D: common_vendor.p({
          label: "验证码",
          name: "captcha",
          required: true
        }),
        E: common_vendor.sr(userFormRef, "eeffd8cc-1", {
          "k": "userFormRef"
        }),
        F: common_vendor.p({
          model: userForm.value,
          ["label-width"]: 85,
          rules
        }),
        G: common_vendor.o(reg)
      });
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/register/register.js.map
