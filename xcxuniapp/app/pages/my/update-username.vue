<template>
	<view style="padding: 50px 20px 0;">
		<input type="text" class="username" v-model="username" />
		<view style="padding: 0 10px; color: gray; font-size: 14px; margin: 10px 0 50px;">
			好名称可以让大家更容易记住你
		</view>
		<button @tap="updateUsername" type="primary" :disabled="isDisable" class="round-button">保 存</button>
	</view>
</template>

<script setup>
	import {
		ref,
		watch
	} from 'vue';

	import {
		useUserStore
	} from '@/stores/user.js'
	const userStore = useUserStore()

	const username = ref('')
	username.value = userStore.user.username;

	const isDisable = ref(true)

	watch(username, value => {
		if (value == userStore.user.username || value.length <= 2) {
			isDisable.value = true;
		} else {
			isDisable.value = false;
		}
	})

	import userApi from '@/api/user.js'
	const updateUsername = async () => {
		let updateRes = await userApi.updateUsername(userStore.user.id, username.value)
		userStore.refresh(updateRes.data.token, updateRes.data.user);
		uni.showToast({
			title: "名称已更新"
		})
	}
</script>

<style lang="scss">
	.username {
		border-bottom: 1px solid #55aa7f;
		padding: 10px;
		font-size: 16px;
	}
</style>