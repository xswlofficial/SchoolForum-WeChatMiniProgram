<template>
	<view style="padding: 20px;">
		<uni-forms ref="articleFormRef" :rules="rules" :model="articleForm">
			<uni-forms-item label="" name="title">
				<uni-easyinput v-model="articleForm.title" placeholder="标题" />
			</uni-forms-item>
			<uni-forms-item label="" name="categoryId">
				<uni-data-select v-model="articleForm.categoryId" :localdata="categoryList"></uni-data-select>
			</uni-forms-item>
			<uni-forms-item label="" name="details">
				<editor class="detailsEditor" id="detailsEditor" placeholder="输入正文..." @input="editorInput" @ready="onEditorReady"></editor>
			</uni-forms-item>
		</uni-forms>
		<view class="button-group">
			<button type="primary" class="round-button publish-btn" @tap="publish">发 布</button>
			<view class="upload-button" @tap="chooseImage">
				<uni-icons type="image" size="22" color="#fff"></uni-icons>
			</view>
		</view>
		<view v-if="uploading" class="upload-progress">
			<text>上传中...</text>
		</view>
	</view>
</template>

<script setup>
	import { ref } from 'vue';
	import config from '@/config/config.js'
	import fileApi from '@/api/file.js'
	
	const uploading = ref(false)
	const isPublishing = ref(false)
	const editorContext = ref(null)
	const pendingImages = ref(0)
	const insertingImages = ref(0)
	
	const onEditorReady = () => {
		uni.createSelectorQuery().select('#detailsEditor').context((res) => {
			editorContext.value = res.context
		}).exec()
	}
	
	const validateImage = (filePath) => {
		return new Promise((resolve, reject) => {
			uni.getFileInfo({
				filePath: filePath,
				success: (res) => {
					const maxSize = 10 * 1024 * 1024
					if (res.size > maxSize) {
						reject(new Error('图片大小不能超过10MB'))
						return
					}
					const ext = filePath.toLowerCase().split('.').pop()
					const allowedExts = ['jpg', 'jpeg', 'png', 'gif', 'webp']
					if (!allowedExts.includes(ext)) {
						reject(new Error('仅支持 jpg、jpeg、png、gif、webp 格式图片'))
						return
					}
					resolve(true)
				},
				fail: () => {
					reject(new Error('获取文件信息失败'))
				}
			})
		})
	}
	
	const chooseImage = async () => {
		try {
			const tempFilePaths = await new Promise((resolve, reject) => {
				uni.chooseImage({
					count: 1,
					sizeType: ['compressed'],
					sourceType: ['album', 'camera'],
					success: (res) => {
						resolve(res.tempFilePaths)
					},
					fail: (err) => {
						reject(err)
					}
				})
			})
			
			const filePath = tempFilePaths[0]
			
			try {
				await validateImage(filePath)
			} catch (validateError) {
				uni.showToast({
					title: validateError.message,
					icon: 'none'
				})
				return
			}
			
			uploading.value = true
			pendingImages.value++
			insertingImages.value++
			
			try {
				const res = await fileApi.uploadFile(filePath)
				
				if (res.code === 20000) {
					const fileName = res.data.fileName
					
					const urlRes = await fileApi.getFileUrl(fileName)
					
					let imageUrl = ''
					if (urlRes.code === 20000 && urlRes.data) {
						imageUrl = urlRes.data
					} else {
						imageUrl = `${config.apiBaseUrl}/files/${fileName}`
					}
					
					if (editorContext.value) {
						await new Promise((resolve) => {
							editorContext.value.insertImage({
								src: imageUrl,
								alt: '图片',
								width: '100%'
							})
							setTimeout(resolve, 1000)
						})
					} else {
						uni.showToast({
							title: '编辑器未就绪，请稍后重试',
							icon: 'none'
						})
					}
					
					uni.showToast({
						title: '图片插入成功',
						icon: 'success'
					})
				} else {
					uni.showToast({
						title: res.msg || '上传失败',
						icon: 'none'
					})
				}
			} catch (uploadError) {
				console.error('上传失败:', uploadError)
				uni.showToast({
					title: '上传失败，请重试',
					icon: 'none'
				})
			} finally {
				uploading.value = false
				pendingImages.value = Math.max(0, pendingImages.value - 1)
				insertingImages.value = Math.max(0, insertingImages.value - 1)
			}
			
		} catch (chooseError) {
			if (chooseError.errMsg && chooseError.errMsg.indexOf('cancel') === -1) {
				console.error('选择图片失败:', chooseError)
				uni.showToast({
					title: '选择图片失败',
					icon: 'none'
				})
			}
		}
	}
	
	
	const editorInput = (e) => {
		articleForm.value.details = e.detail.html;
	}

	import articleApi from '@/api/article.js'
	const publish = () => {
		if (isPublishing.value) {
			return
		}
		
		if (pendingImages.value > 0 || uploading.value || insertingImages.value > 0) {
			uni.showToast({
				title: '图片正在处理中，请稍候发布',
				icon: 'none'
			})
			return
		}
		
		articleFormRef.value.validate().then(async res => {
			isPublishing.value = true
			
			try {
				await articleApi.addArticle(articleForm.value);
				articleForm.value = {}
				articleFormRef.value.clearValidate()
				uni.createSelectorQuery().select('#detailsEditor').context((res) => {
						res.context.clear()
					}).exec() 
					
					
				uni.navigateTo({
					url: '/pages/article/publishSuccess'
				})
			} catch (error) {
				console.error('发布失败:', error)
				uni.showToast({
					title: '发布失败，请重试',
					icon: 'none'
				})
			} finally {
				isPublishing.value = false
			}
			
		}).catch(err => {
			console.log('err', articleForm.value);
		})
	}

	const articleFormRef = ref()
	const rules = ref({
		title: {
			rules: [{
				required: true,
				errorMessage: '请输入标题',
			}]
		},
		categoryId: {
			rules: [{
				required: true,
				errorMessage: '请选择分类',
			}]
		},
		details: {
			rules: [{
				required: true,
				errorMessage: '请输入正文',
			}]
		}
	})
	
	const articleForm = ref({})

	const categoryList = ref([])

	import baseApi from '@/api/base.js'
	import { onLoad } from '@dcloudio/uni-app'
	onLoad(async () => {
		let res = await baseApi.getParamListByBaseName("articleType")
		categoryList.value = res.data.map(item => {
			return {
				value: item.paramValue,
				text: item.paramName
			}
		});
	})
</script>

<style lang="scss">
	.detailsEditor {
		border: 1px solid #e5e5e5;
		padding: 10px;
		border-radius: 5px;
		height: 100vh-35;
	}
	
	.button-group {
		display: flex;
		align-items: center;
		justify-content: space-between;
		margin-top: 10px;
	}
	
	.publish-btn {
		flex: 1;
		margin-right: 15px;
	}
	
	.upload-button {
		width: 44px;
		height: 44px;
		background-color: #55aa7f;
		border-radius: 50%;
		display: flex;
		align-items: center;
		justify-content: center;
		flex-shrink: 0;
	}
	
	.upload-progress {
		position: fixed;
		top: 50%;
		left: 50%;
		transform: translate(-50%, -50%);
		background-color: rgba(0, 0, 0, 0.7);
		color: #fff;
		padding: 20px 40px;
		border-radius: 10px;
		z-index: 9999;
	}
</style>
