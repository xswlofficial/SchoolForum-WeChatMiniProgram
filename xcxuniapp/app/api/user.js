import request from "@/utils/request";

export default {
	countUserByName(username) {
		return request({
			url: `/user/count/${username}`
		})
	},
	sendSms(phone) {
		return request({
			url: `/user/sms/${phone}`
		})
	},
	checkSmsCode(phone,code) {
		return request({
			url: `/user/sms/check`,
			data: {
				phone,code
			}
		})
	},
	regUser(user) {
		return request({
			url: `/user/reg`,
			method: 'POST',
			data: user
		})
	},
	
	login(user) {
		return request({
			url: `/user/login`,
			method: 'POST',
			data: user
		})
	},
	
	getUserInfo(token) {
		return request({
			url: `/user/info`,
			method: 'GET',
			data: {token}
		})
	},
	
	logout() {
		return request({
			url: `/user/logout`,
			method: 'POST'
		})
	},
	
	updateUserAvatar(userId, avatar) {
		return request({
			url: `/user/avatar`,
			method: 'PUT',
			params: {
				userId, avatar
			}
		})
	},
	
	updateUsername(userId, username) {
		return request({
			url: `/user/username`,
			method: 'PUT',
			params: {
				userId,username
			}
		})
	},

	updateSex(userId, sex) {
		return request({
			url: `/user/sex`,
			method: 'PUT',
			params: {
				userId,sex
			}
		})
	},

	updateSchool(userId, school) {
		return request({
			url: `/user/school`,
			method: 'PUT',
			params: {
				userId,school
			}
		})
	},

	updatePhone(userId, phone) {
		return request({
			url: `/user/phone`,
			method: 'PUT',
			params: {
				userId,phone
			}
		})
	},
	
	wxlogin(jscode) {
		return request({
			url: `/user/wxlogin`,
			method: 'POST',
			params: {
				jscode
			}
		})
	}
}