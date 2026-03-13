"use strict";
const common_vendor = require("../../common/vendor.js");
const config_config = require("../../config/config.js");
const api_file = require("../../api/file.js");
const api_article = require("../../api/article.js");
const api_base = require("../../api/base.js");
if (!Array) {
  const _easycom_uni_easyinput2 = common_vendor.resolveComponent("uni-easyinput");
  const _easycom_uni_forms_item2 = common_vendor.resolveComponent("uni-forms-item");
  const _easycom_uni_data_select2 = common_vendor.resolveComponent("uni-data-select");
  const _easycom_uni_forms2 = common_vendor.resolveComponent("uni-forms");
  const _easycom_uni_icons2 = common_vendor.resolveComponent("uni-icons");
  (_easycom_uni_easyinput2 + _easycom_uni_forms_item2 + _easycom_uni_data_select2 + _easycom_uni_forms2 + _easycom_uni_icons2)();
}
const _easycom_uni_easyinput = () => "../../uni_modules/uni-easyinput/components/uni-easyinput/uni-easyinput.js";
const _easycom_uni_forms_item = () => "../../uni_modules/uni-forms/components/uni-forms-item/uni-forms-item.js";
const _easycom_uni_data_select = () => "../../uni_modules/uni-data-select/components/uni-data-select/uni-data-select.js";
const _easycom_uni_forms = () => "../../uni_modules/uni-forms/components/uni-forms/uni-forms.js";
const _easycom_uni_icons = () => "../../uni_modules/uni-icons/components/uni-icons/uni-icons.js";
if (!Math) {
  (_easycom_uni_easyinput + _easycom_uni_forms_item + _easycom_uni_data_select + _easycom_uni_forms + _easycom_uni_icons)();
}
const _sfc_main = {
  __name: "publish",
  setup(__props) {
    const uploading = common_vendor.ref(false);
    const isPublishing = common_vendor.ref(false);
    const editorContext = common_vendor.ref(null);
    const pendingImages = common_vendor.ref(0);
    const insertingImages = common_vendor.ref(0);
    const onEditorReady = () => {
      common_vendor.index.createSelectorQuery().select("#detailsEditor").context((res) => {
        editorContext.value = res.context;
      }).exec();
    };
    const validateImage = (filePath) => {
      return new Promise((resolve, reject) => {
        common_vendor.index.getFileInfo({
          filePath,
          success: (res) => {
            const maxSize = 10 * 1024 * 1024;
            if (res.size > maxSize) {
              reject(new Error("图片大小不能超过10MB"));
              return;
            }
            const ext = filePath.toLowerCase().split(".").pop();
            const allowedExts = ["jpg", "jpeg", "png", "gif", "webp"];
            if (!allowedExts.includes(ext)) {
              reject(new Error("仅支持 jpg、jpeg、png、gif、webp 格式图片"));
              return;
            }
            resolve(true);
          },
          fail: () => {
            reject(new Error("获取文件信息失败"));
          }
        });
      });
    };
    const chooseImage = async () => {
      try {
        const tempFilePaths = await new Promise((resolve, reject) => {
          common_vendor.index.chooseImage({
            count: 1,
            sizeType: ["compressed"],
            sourceType: ["album", "camera"],
            success: (res) => {
              resolve(res.tempFilePaths);
            },
            fail: (err) => {
              reject(err);
            }
          });
        });
        const filePath = tempFilePaths[0];
        try {
          await validateImage(filePath);
        } catch (validateError) {
          common_vendor.index.showToast({
            title: validateError.message,
            icon: "none"
          });
          return;
        }
        uploading.value = true;
        pendingImages.value++;
        insertingImages.value++;
        try {
          const res = await api_file.fileApi.uploadFile(filePath);
          if (res.code === 2e4) {
            const fileName = res.data.fileName;
            const urlRes = await api_file.fileApi.getFileUrl(fileName);
            let imageUrl = "";
            if (urlRes.code === 2e4 && urlRes.data) {
              imageUrl = urlRes.data;
            } else {
              imageUrl = `${config_config.config.apiBaseUrl}/files/${fileName}`;
            }
            if (editorContext.value) {
              await new Promise((resolve) => {
                editorContext.value.insertImage({
                  src: imageUrl,
                  alt: "图片",
                  width: "100%"
                });
                setTimeout(resolve, 1e3);
              });
            } else {
              common_vendor.index.showToast({
                title: "编辑器未就绪，请稍后重试",
                icon: "none"
              });
            }
            common_vendor.index.showToast({
              title: "图片插入成功",
              icon: "success"
            });
          } else {
            common_vendor.index.showToast({
              title: res.msg || "上传失败",
              icon: "none"
            });
          }
        } catch (uploadError) {
          common_vendor.index.__f__("error", "at pages/article/publish.vue:142", "上传失败:", uploadError);
          common_vendor.index.showToast({
            title: "上传失败，请重试",
            icon: "none"
          });
        } finally {
          uploading.value = false;
          pendingImages.value = Math.max(0, pendingImages.value - 1);
          insertingImages.value = Math.max(0, insertingImages.value - 1);
        }
      } catch (chooseError) {
        if (chooseError.errMsg && chooseError.errMsg.indexOf("cancel") === -1) {
          common_vendor.index.__f__("error", "at pages/article/publish.vue:155", "选择图片失败:", chooseError);
          common_vendor.index.showToast({
            title: "选择图片失败",
            icon: "none"
          });
        }
      }
    };
    const editorInput = (e) => {
      articleForm.value.details = e.detail.html;
    };
    const publish = () => {
      if (isPublishing.value) {
        return;
      }
      if (pendingImages.value > 0 || uploading.value || insertingImages.value > 0) {
        common_vendor.index.showToast({
          title: "图片正在处理中，请稍候发布",
          icon: "none"
        });
        return;
      }
      articleFormRef.value.validate().then(async (res) => {
        isPublishing.value = true;
        try {
          await api_article.articleApi.addArticle(articleForm.value);
          articleForm.value = {};
          articleFormRef.value.clearValidate();
          common_vendor.index.createSelectorQuery().select("#detailsEditor").context((res2) => {
            res2.context.clear();
          }).exec();
          common_vendor.index.navigateTo({
            url: "/pages/article/publishSuccess"
          });
        } catch (error) {
          common_vendor.index.__f__("error", "at pages/article/publish.vue:199", "发布失败:", error);
          common_vendor.index.showToast({
            title: "发布失败，请重试",
            icon: "none"
          });
        } finally {
          isPublishing.value = false;
        }
      }).catch((err) => {
        common_vendor.index.__f__("log", "at pages/article/publish.vue:209", "err", articleForm.value);
      });
    };
    const articleFormRef = common_vendor.ref();
    const rules = common_vendor.ref({
      title: {
        rules: [{
          required: true,
          errorMessage: "请输入标题"
        }]
      },
      categoryId: {
        rules: [{
          required: true,
          errorMessage: "请选择分类"
        }]
      },
      details: {
        rules: [{
          required: true,
          errorMessage: "请输入正文"
        }]
      }
    });
    const articleForm = common_vendor.ref({});
    const categoryList = common_vendor.ref([]);
    common_vendor.onLoad(async () => {
      let res = await api_base.baseApi.getParamListByBaseName("articleType");
      categoryList.value = res.data.map((item) => {
        return {
          value: item.paramValue,
          text: item.paramName
        };
      });
    });
    return (_ctx, _cache) => {
      return common_vendor.e({
        a: common_vendor.o(($event) => articleForm.value.title = $event),
        b: common_vendor.p({
          placeholder: "标题",
          modelValue: articleForm.value.title
        }),
        c: common_vendor.p({
          label: "",
          name: "title"
        }),
        d: common_vendor.o(($event) => articleForm.value.categoryId = $event),
        e: common_vendor.p({
          localdata: categoryList.value,
          modelValue: articleForm.value.categoryId
        }),
        f: common_vendor.p({
          label: "",
          name: "categoryId"
        }),
        g: common_vendor.o(editorInput),
        h: common_vendor.o(onEditorReady),
        i: common_vendor.p({
          label: "",
          name: "details"
        }),
        j: common_vendor.sr(articleFormRef, "2369dd7e-0", {
          "k": "articleFormRef"
        }),
        k: common_vendor.p({
          rules: rules.value,
          model: articleForm.value
        }),
        l: common_vendor.o(publish),
        m: common_vendor.p({
          type: "image",
          size: "22",
          color: "#fff"
        }),
        n: common_vendor.o(chooseImage),
        o: uploading.value
      }, uploading.value ? {} : {});
    };
  }
};
wx.createPage(_sfc_main);
//# sourceMappingURL=../../../.sourcemap/mp-weixin/pages/article/publish.js.map
