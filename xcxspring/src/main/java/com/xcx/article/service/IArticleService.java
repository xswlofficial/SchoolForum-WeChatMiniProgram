package com.xcx.article.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xcx.article.entity.Article;
import com.baomidou.mybatisplus.extension.service.IService;
import com.xcx.article.vo.ArticleQuery;

import java.util.List;

/**
 * <p>
 *  服务类
 * </p>
 *
 * @author xswl
 * @since 12:20:11
 */
public interface IArticleService extends IService<Article> {

    Page<Article> getArticleList(ArticleQuery param);

    List<Article> getFavoriteList(Integer userId);

    List<Article> getLikesList(Integer userId);

    List<Article> getViewsList(Integer userId);

    List<Article> getArticleListByAuthor(Integer authorId);
}
