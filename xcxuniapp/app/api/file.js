import config from "@/config/config";

export default {
	uploadFile(tempfile) {
		return new Promise((resolve, reject) => {
			uni.uploadFile({
				url: `${config.apiBaseUrl}/file/upload`,
				filePath: tempfile,
				name: 'file',
				formData: {},
				success: (uploadFileRes) => {
					console.log(uploadFileRes.data);
					resolve(JSON.parse(uploadFileRes.data))
				},
				fail(err) {
					console.log("文件上传错误：", err);
				}
			});
		})
	},
	getFileUrl(fileName) {
		return new Promise((resolve, reject) => {
			uni.request({
				url: `${config.apiBaseUrl}/file/${fileName}`,
				method: 'GET',
				success: (res) => {
					resolve(res.data)
				},
				fail(err) {
					console.log("获取文件URL错误：", err);
				}
			});
		})
	}
}