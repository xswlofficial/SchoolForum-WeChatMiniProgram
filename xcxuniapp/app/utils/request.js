import config from "@/config/config";

const request = (option) => {
	return new Promise((resolve, reject) => {
		if(option.params) {
			let res = ""
			for(let key in option.params) {
				res += (key + "=" + option.params[key] + '&');
			}
			option.url = option.url + "?" + res.substring(0,res.length-1);
		}
		
		uni.request({
			url: config.apiBaseUrl + option.url,
			data: option.data || {},
			header: option.header || {},
			method: option.method || 'GET',
			success: (res) => {
					if (res.data.code == 20000) {
						resolve(res.data)
					} else {
						if (res.data.code == 20003) {
							// 未登录
							uni.showToast({
								icon: 'none',
								title: res.data?.msg || '请登录',
								duration: 2500
							})
							setTimeout(function() {
								uni.reLaunch({
									url:'/pages/login'
								})
							}, 2500);
							resolve(res.data)
						} else if (res.data.code == 20006) {
							// 文章不存在
							uni.showToast({
								icon: 'none',
								title: '文章已删除，请刷新页面',
								duration: 2500
							})
							setTimeout(function() {
								uni.navigateBack()
							}, 2500);
							resolve(res.data)
						} else {
							let errInfo = res.data?.msg || '未知错误'
							uni.showToast({
								icon: 'none',
								title: errInfo,
								duration: 2500
							})
							reject(new Error(errInfo))
						}
					}
				},
			fail: (err) => {
				let errorInfo = '';
				if (err.errMsg.includes('timeout')) {
					errorInfo = '请求超时，请稍后重试'
				} else if (err.errMsg.includes('abort')) {
					errorInfo = '请求数据错误，请稍后重试'
				} else {
					errorInfo = '网络请求错误'
				}
				uni.showToast({
					title: errorInfo,
					duration: 5000,
					icon: "none"
				});
				reject(new Error(errorInfo))
			}
		});
	});
}

export default request;