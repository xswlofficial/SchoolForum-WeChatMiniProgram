package com.xcx.article.service;

import java.util.Map;
import java.util.Set;

public interface InteracionService {
    /**
     * 阅读数计数
     * @param articleId
     * @param userId
     */
    public void viewsCount(Long articleId, Integer userId);

    public Long getViewsCount(Long articleId);

    /* 关注 */
    public void follow(Integer authorId, Integer userId);
    /* 取消关注 */
    public void unfollow(Integer authorId, Integer userId);
    /* 是否关注 */
    public boolean isFollow(Integer authorId, Integer userId);
    /* 作者粉丝数 */
    public Long getAuthorFansCount(Integer authorId);
    /* 用户关注数 */
    public Long getUserFollowCount(Integer userId);

    /* 点赞 */
    public void like(Long articleId, Integer authorId, Integer userId);
    /* 取消点赞 */
    public void unlike(Long articleId, Integer authorId, Integer userId);
    /* 是否点赞 */
    public boolean isLike(Long articleId, Integer userId);
    /* 文章获赞数 */
    public Long getArticleLikesCount(Long articleId);
    /* 作者获赞数 */
    public Long getAuthorLikesCount(Integer authorId);
    /* 获取用户点赞列表 */
    Set<Object> getUserLikesList(Integer userId);

    /* 获取互动数据 */
    public Map<String,Object> getInteraction(Long articleId, Integer userId);

    /* 收藏 */
    public void favorite(Long articleId, Integer userId);
    /* 取消收藏 */
    public void unfavorite(Long articleId, Integer userId);
    /* 获取文章收藏数 */
    public Long getArticleFavoritesCount(Long articleId);
    /* 是否收藏文章 */
    public boolean isFavorite(Long articleId, Integer userId);

    /* 获取用户收藏列表 */
    public Set<Object> getUserFavoriteList(Integer userId);
    /* 获取用户收藏数 */
    public Long getUserFavoritesCount(Integer userId);

    /* 获取用户浏览历史列表 */
    public Set<Object> getUserViewsList(Integer userId);

    Map<String, Object> getUserAchieve(Integer userId);
}
