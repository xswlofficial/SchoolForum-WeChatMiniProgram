"use strict";
const utils_request = require("../utils/request.js");
const userApi = {
  countUserByName(username) {
    return utils_request.request({
      url: `/user/count/${username}`
    });
  },
  sendSms(phone) {
    return utils_request.request({
      url: `/user/sms/${phone}`
    });
  },
  checkSmsCode(phone, code) {
    return utils_request.request({
      url: `/user/sms/check`,
      data: {
        phone,
        code
      }
    });
  },
  regUser(user) {
    return utils_request.request({
      url: `/user/reg`,
      method: "POST",
      data: user
    });
  },
  login(user) {
    return utils_request.request({
      url: `/user/login`,
      method: "POST",
      data: user
    });
  },
  getUserInfo(token) {
    return utils_request.request({
      url: `/user/info`,
      method: "GET",
      data: { token }
    });
  },
  logout() {
    return utils_request.request({
      url: `/user/logout`,
      method: "POST"
    });
  },
  updateUserAvatar(userId, avatar) {
    return utils_request.request({
      url: `/user/avatar`,
      method: "PUT",
      params: {
        userId,
        avatar
      }
    });
  },
  updateUsername(userId, username) {
    return utils_request.request({
      url: `/user/username`,
      method: "PUT",
      params: {
        userId,
        username
      }
    });
  },
  updateSex(userId, sex) {
    return utils_request.request({
      url: `/user/sex`,
      method: "PUT",
      params: {
        userId,
        sex
      }
    });
  },
  updateSchool(userId, school) {
    return utils_request.request({
      url: `/user/school`,
      method: "PUT",
      params: {
        userId,
        school
      }
    });
  },
  updatePhone(userId, phone) {
    return utils_request.request({
      url: `/user/phone`,
      method: "PUT",
      params: {
        userId,
        phone
      }
    });
  },
  wxlogin(jscode) {
    return utils_request.request({
      url: `/user/wxlogin`,
      method: "POST",
      params: {
        jscode
      }
    });
  }
};
exports.userApi = userApi;
//# sourceMappingURL=../../.sourcemap/mp-weixin/api/user.js.map
