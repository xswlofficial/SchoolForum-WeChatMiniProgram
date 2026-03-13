<template>
	<view style="padding: 50px 20px 0;">
		<view class="avatar-container">
			<button open-type="chooseAvatar" @chooseavatar="updateAvatar" type="default" class="avatar-button">
				<image :src="user.avatarUrl" style="width: 120px; height: 120px; border-radius: 60px;" mode="aspectFill"></image>
			</button>
			<text class="avatar-tip">点击更换头像</text>
		</view>
	</view>
</template>

<script setup>
	import { useUserStore } from '@/stores/user.js'
	import { storeToRefs } from 'pinia'
	import fileApi from '@/api/file.js'
	import userApi from '@/api/user.js'
	
	const userStore = useUserStore()
	const { user } = storeToRefs(userStore);
	
	const updateAvatar = async (e) => {
		let res = await fileApi.uploadFile(e.detail.avatarUrl)
		let updateRes = await userApi.updateUserAvatar(user.value.id, res.data.fileName)
		userStore.refresh(updateRes.data.token, updateRes.data.user);
		uni.showToast({
			title: "头像已更新"
		})
	}
</script>

<style lang="scss">
	.avatar-container {
		display: flex;
		flex-direction: column;
		align-items: center;
		
		.avatar-button {
			background-color: transparent;
			padding: 0;
			margin: 0;
			border: none;
			
			image {
				display: block;
			}
		}
		
		.avatar-tip {
			margin-top: 20px;
			font-size: 16px;
			color: #55aa7f;
		}
	}
</style>