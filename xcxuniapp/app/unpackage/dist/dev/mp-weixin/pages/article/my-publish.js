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
  __name: "my-publish",
  setup(__props) {
    let authorId = "";
    const dataList = common_vendor.ref([]);
    common_vendor.onLoad(async (option) => {
      let res = await api_article.articleApi.getMyPublish(option.authorId);
      dataList.value = res.data;
      authorId = option.authorId;
    });
    const viewDetail = (id) => {
      common_vendor.index.navigateTo({
        url: "/pages/article/article?id=" + id
      });
    };
    const deleteArticle = (id) => {
      common_vendor.index.showModal({
        title: "删除确认",
        content: "您确认删除该记录？",
        success: function(res) {
          if (res.confirm) {
            api_article.articleApi.deleteArticle(id).then(async (deleteRes) => {
              common_vendor.index.showToast({
                title: "删除成功"
              });
              let res2 = await api_article.articleApi.getMyPublish(authorId);
              dataList.value = res2.data;
            });
          } else if (res.cancel) {
            common_vendor.index.__f__("log", "at pages/article/my-publish.vue:45", "取消删除");
          }
        }
      });
    };
    return (_ctx, _cache) => {
      return {
        a: common_vendor.f(dataList.value, (item, index, i0) => {
          return {
            a: common_vendor.o(($event) => deleteArticle(item.id), item.id),
            b: common_vendor.o(($event) => viewDetail(item.id), item.id),
            c: item.id,
            d: "b10f03a8-0-" + i0,
            e: common_vendor.p({
              localdata: item
            })
          };
        })
      };
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/article/my-publish.js.map
