<template>
	<view>
		<m-card @longpress="deleteArticle(item.id)" @tap="viewDetail(item.id)" v-for="(item,index) in dataList"
			:key="item.id" :localdata="item"></m-card>
	</view>
</template>

<script setup>
	import {
		onLoad
	} from '@dcloudio/uni-app'
	import articleApi from '@/api/article.js'
	import {
		ref
	} from 'vue';
	
	let authorId = ''
	const dataList = ref([])
	onLoad(async (option) => {
		let res = await articleApi.getMyPublish(option.authorId);
		dataList.value = res.data;
		authorId = option.authorId;
	})

	const viewDetail = (id) => {
		uni.navigateTo({
			url: '/pages/article/article?id=' + id
		})
	}

	const deleteArticle = (id) => {
		uni.showModal({
			title: '删除确认',
			content: '您确认删除该记录？',
			success: function(res) {
				if (res.confirm) {
					articleApi.deleteArticle(id).then(async deleteRes => {
						uni.showToast({
							title: '删除成功'
						})
						let res = await articleApi.getMyPublish(authorId);
						dataList.value = res.data;
					})
				} else if (res.cancel) {
					console.log('取消删除');
				}
			}
		});
	}
</script>

<style lang="scss">

</style>