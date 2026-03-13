<template>
	<view style="padding: 0 20px;">
		<view class="item" @tap="updateAvatar">
			<view class="label">
				头像
			</view>
			<view class="value">
				<image :src="user.avatarUrl" style="width: 56px; border-radius: 28px; background-color: gray;" mode="widthFix"></image>
				<uni-icons type="right" color="gray" size="16"></uni-icons>
			</view>
		</view>
		<view class="item" @tap="updateUsername">
			<view class="label">
				账号名称
			</view>
			<view class="value">
				<text>{{user.username}}</text>
				<uni-icons type="right" color="gray" size="16"></uni-icons>
			</view>
		</view>
		<view class="item">
			<view class="label">
				用户等级
			</view>
			<view class="value">
				<text>{{user.level}}</text>
				<uni-icons type="right" color="white" size="16"></uni-icons>
			</view>
		</view>
		<view class="item" @tap="updateSex">
			<view class="label">
				性别
			</view>
			<view class="value">
				<text>{{sex}}</text>
				<uni-icons type="right" color="gray" size="16"></uni-icons>
			</view>
		</view>
		<view class="item" @tap="updateSchool">
			<view class="label">
				学院
			</view>
			<view class="value">
				<text>{{school}}</text>
				<uni-icons type="right" color="gray" size="16"></uni-icons>
			</view>
		</view>
		<view class="item" @tap="updatePhone">
			<view class="label">
				电话
			</view>
			<view class="value">
				<text>{{user.phone}}</text>
				<uni-icons type="right" color="gray" size="16"></uni-icons>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		useUserStore
	} from '@/stores/user.js'
	import {
		storeToRefs
	} from 'pinia'
	const userStore = useUserStore()
	const {
		user
	} = storeToRefs(userStore);
	
	const updateUsername = () => {
		uni.navigateTo({
			url: '/pages/my/update-username'
		})
	}
	
	const updateAvatar = () => {
		uni.navigateTo({
			url: '/pages/my/update-avatar'
		})
	}
	
	const updateSex = () => {
		uni.navigateTo({
			url: '/pages/my/update-sex'
		})
	}
	
	const updateSchool = () => {
		uni.navigateTo({
			url: '/pages/my/update-school'
		})
	}
	
	const updatePhone = () => {
		uni.navigateTo({
			url: '/pages/my/update-phone'
		})
	}
	
	import { computed } from 'vue'
	let sex = computed(() => {
		if(user.value.sex == 'M') {
			return "男"
		} else if(user.value.sex == 'F') {
			return "女"
		} else {
			return "保密"
		}
	})
	
	let school = computed(() => {
		switch(user.value.school) {
			case '0':
				return "计算机学院";
			case '1':
				return "信息学院";
			case '2':
				return "工业自动化学院";
			case '3':
				return "商学院";
			case '4':
				return "会计与金融学院";
			case '5':
				return "民商法律学院";
			case '6':
				return "外国语学院";
			case '7':
				return "设计与艺术学院";
			case '8':
				return "数理与土木工程学院";
			case '9':
				return "材料与环境学院";
			case '10':
				return "航空学院";
			case '11':
				return "布莱恩特学院";
			case '12':
				return "中美国际学院";
		}
	})
</script>

<style lang="scss">
	.item {
		border-bottom: 1px solid #eeeeee;
		padding: 20px 0px;
		display: flex;
		justify-content: space-between;
		align-items: center;
		font-size: 18px;
		color: #333333;
		.value {
			display: flex;
			align-items: center;
			justify-content: flex-end;
			text {
				margin-left: 10px;
			}
		}
	}
</style>