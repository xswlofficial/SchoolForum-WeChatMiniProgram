<template>
	<view class="update-view">
		<view class="form-item">
			<text class="form-label">学院</text>
			<view class="form-content">
				<uni-data-select v-model="userForm.school" :localdata="schools" placeholder="请选择学院" />
			</view>
		</view>
		<button @tap="updateSchool" type="primary" class="round-button">保 存</button>
	</view>
</template>

<script setup>
	import { ref } from 'vue';
	import { useUserStore } from '@/stores/user.js'
	import userApi from '@/api/user.js'
	import baseApi from '@/api/base.js'
	import { onLoad } from '@dcloudio/uni-app'
	
	const userStore = useUserStore()
	const userForm = ref({ 
		school: userStore.user.school || '0' 
	})
	const schools = ref([])
	
	onLoad(() => {
		baseApi.getParamListByBaseName('school').then(res => {
			schools.value = res.data.map(item => {
				return {
					text: item.paramName,
					value: item.paramValue
				}
			});
		})
	})
	
	const updateSchool = async () => {
		let updateRes = await userApi.updateSchool(userStore.user.id, userForm.value.school)
		userStore.refresh(updateRes.data.token, updateRes.data.user);
		uni.showToast({
			title: "学院已更新"
		})
	}
</script>

<style lang="scss">
	.update-view {
		padding: 50px 20px 0;
	}
	
	.form-item {
		display: flex;
		align-items: center;
		margin-bottom: 40px;
		
		.form-label {
			width: 85px;
			font-size: 16px;
			color: #333;
		}
		
		.form-content {
			flex: 1;
		}
	}
</style>