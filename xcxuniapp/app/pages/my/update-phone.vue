<template>
	<view class="update-view">
		<view class="form-item">
			<text class="form-label">当前电话</text>
			<view class="form-content">
				<text class="current-phone">{{ userStore.user.phone || '未设置' }}</text>
			</view>
		</view>
		<view class="form-item">
			<text class="form-label">新电话号码</text>
			<view class="form-content">
				<uni-easyinput v-model="userForm.phone" placeholder="请输入新电话号码" />
			</view>
		</view>
		<view class="form-item">
			<text class="form-label">验证码</text>
			<view class="form-content">
				<view style="display: flex; gap: 10px;">
					<uni-easyinput style="flex: 1;" v-model="userForm.captcha" placeholder="请输入验证码" />
					<button type="default" style="width: 120px; height: 35px; line-height: 35px;" size="mini"
						:disabled="isCountdown" @tap="getCaptcha">
						<text v-if="!isCountdown">获取验证码</text>
						<text v-else>{{ ttl }}s后重发</text>
					</button>
				</view>
			</view>
		</view>
		<button @tap="updatePhone" type="primary" class="round-button">保 存</button>
	</view>
</template>

<script setup>
	import { ref, watch } from 'vue';
	import { useUserStore } from '@/stores/user.js'
	import userApi from '@/api/user.js'
	import { onLoad } from '@dcloudio/uni-app'
	
	const userStore = useUserStore()
	const userForm = ref({ 
		phone: '',
		captcha: ''
	})
	const isCountdown = ref(false)
	const ttl = ref(60)
	let countdownId = ''
	
	const getCaptcha = () => {
		if (!userForm.value.phone) {
			uni.showToast({
				icon: 'none',
				title: '请先输入新电话号码'
			})
			return
		}
		
		// 验证手机号格式
		const phoneRule = /^1[3-9]\d{9}$/
		if (!phoneRule.test(userForm.value.phone)) {
			uni.showToast({
				icon: 'none',
				title: '请输入正确的电话号码'
			})
			return
		}
		
		// 发送验证码
		userApi.sendSms(userForm.value.phone).then(res => {
			isCountdown.value = true
			countdownId = setInterval(() => {
				ttl.value--
			}, 1000)
			uni.showToast({
				title: '验证码已发送'
			})
		})
	}
	
	// 监听倒计时
	watch(ttl, (value) => {
		if (value <= 0) {
			clearInterval(countdownId)
			isCountdown.value = false
			ttl.value = 60
		}
	})
	
	const updatePhone = async () => {
		// 验证表单
		if (!userForm.value.phone || !userForm.value.captcha) {
			uni.showToast({
				icon: 'none',
				title: '请填写完整信息'
			})
			return
		}
		
		// 验证手机号格式
		const phoneRule = /^1[3-9]\d{9}$/
		if (!phoneRule.test(userForm.value.phone)) {
			uni.showToast({
				icon: 'none',
				title: '请输入正确的电话号码'
			})
			return
		}
		
		// 验证验证码
		let checkRes = await userApi.checkSmsCode(userForm.value.phone, userForm.value.captcha)
		if (!checkRes.data) {
			uni.showToast({
				icon: 'none',
				title: '验证码错误'
			})
			return
		}
		
		// 更新电话
		let updateRes = await userApi.updatePhone(userStore.user.id, userForm.value.phone)
		userStore.refresh(updateRes.data.token, updateRes.data.user)
		uni.showToast({
			title: "电话已更新"
		})
		// 返回上一页
		uni.navigateBack()
	}
</script>

<style lang="scss">
	.update-view {
		padding: 50px 20px 0;
	}
	
	.form-item {
		display: flex;
		align-items: center;
		margin-bottom: 30px;
		
		.form-label {
			width: 100px;
			font-size: 16px;
			color: #333;
		}
		
		.form-content {
			flex: 1;
			
			.current-phone {
				font-size: 16px;
				color: #666;
			}
		}
	}
	
	.round-button {
		width: 100%;
		height: 48px;
		border-radius: 24px;
		background-color: #55aa7f;
		color: white;
		font-size: 16px;
		margin-top: 20px;
	}
</style>