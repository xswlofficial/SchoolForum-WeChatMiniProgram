package com.xcx.article.service.impl;

import com.xcx.article.service.InteracionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

@Service
public class InteracionServiceImpl implements InteracionService {
    @Autowired
    private RedisTemplate redisTemplate;

    private String viewsCountKey(Long articleId) {
        return "views:count" + articleId;
    }

    @Override
    public void viewsCount(Long articleId, Integer userId) {
        redisTemplate.opsForValue().increment(viewsCountKey(articleId));
        //记录用户浏览历史，使用时间戳作为score，实现按时间排序
        redisTemplate.opsForZSet().add(userViewsKey(userId), articleId, System.currentTimeMillis());
    }

    @Override
    public Long getViewsCount(Long articleId) {
        Object obj = redisTemplate.opsForValue().get(viewsCountKey(articleId));
        return Long.parseLong(obj != null ? obj + "" : "0");
    }

    private String authorFansKey(Integer authorId) {
        return "author:fans" + authorId;
    }

    private String userFollowKey(Integer userId) {
        return "user:follow" + userId;
    }

    @Override
    public void follow(Integer authorId, Integer userId) {
        //作者的粉丝列表
        redisTemplate.opsForSet().add(authorFansKey(authorId), userId);
        //用户的关注列表
        redisTemplate.opsForSet().add(userFollowKey(userId), authorId);
    }

    @Override
    public void unfollow(Integer authorId, Integer userId) {
        //作者的粉丝列表
        redisTemplate.opsForSet().remove(authorFansKey(authorId), userId);
        //用户的关注列表
        redisTemplate.opsForSet().remove(userFollowKey(userId), authorId);
    }

    @Override
    public boolean isFollow(Integer authorId, Integer userId) {
        return Boolean.TRUE.equals(redisTemplate.opsForSet().isMember(authorFansKey(authorId), userId));
    }

    @Override
    public Long getAuthorFansCount(Integer authorId) {
        return redisTemplate.opsForSet().size(authorFansKey(authorId));
    }

    @Override
    public Long getUserFollowCount(Integer userId) {
        return redisTemplate.opsForSet().size(userFollowKey(userId));
    }

    private String articleLikesKey(Long articleId) {
        return "article:likes" + articleId;
    }

    private String authorLikesKey(Integer authorId) {
        return "author:likes" + authorId;
    }

    private String userLikesKey(Integer userId) {
        return "user:likes" + userId;
    }

    @Override
    public void like(Long articleId, Integer authorId, Integer userId) {
        //文章的点赞列表
        redisTemplate.opsForSet().add(articleLikesKey(articleId), userId);
        //作者的点赞列表
        redisTemplate.opsForSet().add(authorLikesKey(authorId), userId + "|" + articleId);
        //用户的点赞列表
        redisTemplate.opsForSet().add(userLikesKey(userId), articleId);
    }

    @Override
    public void unlike(Long articleId, Integer authorId, Integer userId) {
        //文章的点赞列表
        redisTemplate.opsForSet().remove(articleLikesKey(articleId), userId);
        //作者的点赞列表
        redisTemplate.opsForSet().remove(authorLikesKey(authorId), userId + "|" + articleId);
        //用户的点赞列表
        redisTemplate.opsForSet().remove(userLikesKey(userId), articleId);
    }

    @Override
    public boolean isLike(Long articleId, Integer userId) {
        return Boolean.TRUE.equals(redisTemplate.opsForSet().isMember(articleLikesKey(articleId), userId));
    }

    @Override
    public Long getArticleLikesCount(Long articleId) {
        Long size = redisTemplate.opsForSet().size(articleLikesKey(articleId));
        return size != null ? size : 0;
    }

    @Override
    public Long getAuthorLikesCount(Integer authorId) {
        Long size = redisTemplate.opsForSet().size(authorLikesKey(authorId));
        return size != null ? size : 0;
    }

    @Override
    public Set<Object> getUserLikesList(Integer userId) {
        return redisTemplate.opsForSet().members(userLikesKey(userId));
    }

    @Override
    public Map<String, Object> getInteraction(Long articleId, Integer userId) {
        Map<String,Object> data = new HashMap<>();
        data.put("isLike", isLike(articleId, userId));
        data.put("articleLikesCount", getArticleLikesCount(articleId));
        data.put("isFavorite", isFavorite(articleId, userId));
        data.put("articleFavoriteCount", getArticleFavoritesCount(articleId));
        return data;
    }

    private String articleFavoriteKey(Long articleId) {
        return "article:favorite" + articleId;
    }

    private String userFavoriteKey(Integer userId) {
        return "user:favorite" + userId;
    }

    private String userViewsKey(Integer userId) {
        return "user:views" + userId;
    }

    @Override
    public void favorite(Long articleId, Integer userId) {
        //文章收藏列表
        redisTemplate.opsForSet().add(articleFavoriteKey(articleId), userId);
        //用户收藏列表
        redisTemplate.opsForSet().add(userFavoriteKey(userId), articleId);
    }

    @Override
    public void unfavorite(Long articleId, Integer userId) {
        //文章收藏列表
        redisTemplate.opsForSet().remove(articleFavoriteKey(articleId), userId);
        //用户收藏列表
        redisTemplate.opsForSet().remove(userFavoriteKey(userId), articleId);
    }

    @Override
    public Long getArticleFavoritesCount(Long articleId) {
        return redisTemplate.opsForSet().size(articleFavoriteKey(articleId));
    }

    @Override
    public boolean isFavorite(Long articleId, Integer userId) {
        return Boolean.TRUE.equals(redisTemplate.opsForSet().isMember(articleFavoriteKey(articleId), userId));
    }

    @Override
    public Set<Object> getUserFavoriteList(Integer userId) {
        return redisTemplate.opsForSet().members(userFavoriteKey(userId));
    }

    @Override
    public Long getUserFavoritesCount(Integer userId) {
        return redisTemplate.opsForSet().size(userFavoriteKey(userId));
    }

    @Override
    public Set<Object> getUserViewsList(Integer userId) {
        // 获取用户浏览历史，按时间戳倒序排列（最新的在前面，最早在后面）- 这样最新浏览的会在列表最上方
        return redisTemplate.opsForZSet().reverseRange(userViewsKey(userId), 0, -1);
    }

    @Override
    public Map<String, Object> getUserAchieve(Integer userId) {
        Map<String,Object> data = new HashMap<>();
        data.put("userFansCount", getAuthorFansCount(userId));
        data.put("userFollowsCount", getUserFollowCount(userId));
        data.put("userLikesCount", getAuthorLikesCount(userId));
        data.put("userFavoritesCount", getUserFavoritesCount(userId));
        return data;
    }
}
