<template>
	<view class="update-view">
		<view class="form-item">
			<text class="form-label">性别</text>
			<view class="form-content">
				<uni-data-checkbox v-model="userForm.sex" :localdata="sexs" />
			</view>
		</view>
		<button @tap="updateSex" type="primary" class="round-button">保 存</button>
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
		sex: userStore.user.sex || 'X' 
	})
	const sexs = ref([])
	
	onLoad(() => {
		baseApi.getParamListByBaseName('sex').then(res => {
			sexs.value = res.data.map(item => {
				return {
					text: item.paramName,
					value: item.paramValue
				}
			});
		})
	})
	
	const updateSex = async () => {
		let updateRes = await userApi.updateSex(userStore.user.id, userForm.value.sex)
		userStore.refresh(updateRes.data.token, updateRes.data.user);
		uni.showToast({
			title: "性别已更新"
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
			
			.uni-data-checkbox {
				margin: 0;
				
				.uni-data-checkbox__icon {
					margin-right: 5px;
				}
				
				.uni-data-checkbox__text {
					margin-right: 20px;
				}
			}
		}
	}
</style>