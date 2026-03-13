<template>
	<view>
		<view style="text-align: center; margin: 100px 0 0 0;">
			<image style="width: 100px;" src="/static/icon/校园论坛.png" mode="widthFix"></image>
		</view>
		<view class="form-view">
			<uni-forms ref="userFormRef" :model="userForm" :rules="rules">
				<uni-forms-item name="username">
					<uni-easyinput trim="all" prefixIcon="person" v-model="userForm.username"
						placeholder="用户名"></uni-easyinput>
				</uni-forms-item>
				<uni-forms-item name="password">
					<uni-easyinput trim="all" prefixIcon="locked" type="password" v-model="userForm.password"
						placeholder="密码"></uni-easyinput>
				</uni-forms-item>
			</uni-forms>
			<button type="primary" class="round-button" @tap="login">登 录</button>
		</view>
		<view class="other-view">
			<text>忘记密码</text>
			<text @tap="toReg">新用户注册</text>
		</view>
	</view>
	<view class="bottom-view">
		<view class="icon" style="background-color: skyblue;">
			<uni-icons type="qq" size="32" color="white"></uni-icons>
		</view>
		<view class="icon" style="background-color: lightgreen;" @tap="wxlogin">
			<uni-icons type="weixin" size="32" color="white"></uni-icons>
		</view>
		<view class="icon" style="background-color: orangered;">
			<uni-icons type="weibo" size="32" color="white"></uni-icons>
		</view>
	</view>
</template>

<script setup>
	import {
		ref
	} from 'vue';
	
	import userApi from '@/api/user.js'
	
	const wxlogin = async() => {
		//获取jscode
		let { code } = await uni.login({
			provider: 'weixin'
		})
		//调用后端,换取
		let res = await userApi.wxlogin(code);
		await userStore.getUserInfo(res.data);
		
		uni.showToast({
			title: "微信登录成功"
		})
		
		setTimeout(function() {
			uni.switchTab({
				url: '/pages/index/index'
			})
		}, 1000);
	}
	
	const userForm = ref({})

	const userFormRef = ref()

	import {
		useUserStore
	} from '@/stores/user.js'
	let userStore = useUserStore()

	const login = () => {
		userFormRef.value.validate().then(async res => {
			try {
				//登录
				let loginRes = await userStore.login(userForm.value.username, userForm.value.password);
				//获取用户信息
				await userStore.getUserInfo(loginRes.data);
				//提示
				uni.showToast({
					title: "登录成功"
				})
				//跳转
				setTimeout(function() {
					uni.switchTab({
						url: '/pages/index/index'
					})
				}, 1000);
			} catch (err) {
				//登录失败，request.js已处理错误提示
				console.log('登录失败：', err);
			}
		}).catch(err => {
			console.log('表单错误信息：', err);
		})
	}

	const rules = {
		username: {
			rules: [{
					required: true,
					errorMessage: '请输入用户名',
				},
				{
					minLength: 3,
					maxLength: 50,
					errorMessage: '用户名长度在 {minLength} 到 {maxLength} 个字符',
				}
			]
		},
		password: {
			rules: [{
					required: true,
					errorMessage: '请输入密码',
				},
				{
					minLength: 6,
					maxLength: 20,
					errorMessage: '密码长度在 {minLength} 到 {maxLength} 个字符',
				}
			]
		}
	}

	const toReg = () => {
		uni.navigateTo({
			url: '/pages/register/register'
		})
	}
</script>

<style lang="scss">
	.form-view {
		padding: 30px 30px 10px;
	}

	.other-view {
		padding: 0 30px;
		display: flex;
		justify-content: space-between;
		color: blue;
	}

	.bottom-view {
		box-sizing: border-box;
		position: fixed;
		bottom: 50px;
		display: flex;
		justify-content: space-around;
		padding: 0 30px;
		width: 100%;

		.icon {
			width: 46px;
			height: 46px;
			border-radius: 23px;
			display: flex;
			justify-content: center;
			align-items: center;
		}
	}
</style>