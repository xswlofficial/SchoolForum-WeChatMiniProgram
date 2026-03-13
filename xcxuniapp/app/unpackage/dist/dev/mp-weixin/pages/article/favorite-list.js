"use strict";
const common_vendor = require("../../common/vendor.js");
const api_article = require("../../api/article.js");
if (!Array) {
  const _easycom_m_card2 = common_vendor.resolveComponent("m-card");
  _easycom_m_card2();
}
const _easycom_m_card = () => "../../components/global/m-card.js";
if (!Math) {
  _easycom_m_card();
}
const _sfc_main = {
  __name: "favorite-list",
  setup(__props) {
    const dataList = common_vendor.ref([]);
    common_vendor.onLoad(async (option) => {
      let res = await api_article.articleApi.getFavoriteList(option.userId);
      dataList.value = res.data;
    });
    const viewDetail = (id) => {
      common_vendor.index.navigateTo({
        url: "/pages/article/article?id=" + id
      });
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.f(dataList.value, (item, index, i0) => {
          return {
            a: common_vendor.o(($event) => viewDetail(item.id), item.id),
            b: item.id,
            c: "b99e5a3e-0-" + i0,
            d: common_vendor.p({
              localdata: item
            })
          };
        })
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/article/favorite-list.js.map
