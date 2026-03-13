package com.xcx.article.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xcx.article.entity.Article;
import com.xcx.article.mapper.ArticleMapper;
import com.xcx.article.service.IArticleService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.xcx.article.service.InteracionService;
import com.xcx.article.vo.ArticleQuery;
import com.xcx.file.utils.MinioUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author xswl
 * @since 12:20:11
 */
@Service
public class ArticleServiceImpl extends ServiceImpl<ArticleMapper, Article> implements IArticleService {

    @Override
    public Page<Article> getArticleList(ArticleQuery param) {
        Page<Article> page = new Page<>(param.getPageNo(), param.getPageSize());
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        wrapper.like(StringUtils.hasLength(param.getTitle()), Article::getTitle, param.getTitle());
        wrapper.eq(param.getCategoryId() != null, Article::getCategoryId, param.getCategoryId());
        wrapper.orderByDesc(Article::getId);
        this.page(page, wrapper);
        return page;
    }

    @Autowired
    private InteracionService interacionService;
    @Autowired
    private MinioUtils minioUtils;

    @Override
    public List<Article> getFavoriteList(Integer userId) {
        Set<Object> articleIdList = interacionService.getUserFavoriteList(userId);
        if (articleIdList.isEmpty()) {
            return null;
        }

        return getArticlesByCondition(wrapper -> wrapper.in(Article::getId, articleIdList));
    }

    @Override
    public List<Article> getLikesList(Integer userId) {
        Set<Object> articleIdList = interacionService.getUserLikesList(userId);
        if (articleIdList.isEmpty()) {
            return null;
        }

        return getArticlesByCondition(wrapper -> wrapper.in(Article::getId, articleIdList));
    }

    @Override
    public List<Article> getViewsList(Integer userId) {
        Set<Object> articleIdSet = interacionService.getUserViewsList(userId);
        if (articleIdSet.isEmpty()) {
            return new ArrayList<>(); // 返回空列表而不是null，避免前端出错
        }

        // 将Redis中按时间戳倒序排序的ID集转换为列表，保持原有顺序（时间倒序：最新在前，最早在后）
        List<Long> orderedIdList = articleIdSet.stream()
            .map(obj -> Long.valueOf(obj.toString()))
            .collect(Collectors.toList());

        // 查询对应的所有文章
        if (!orderedIdList.isEmpty()) {
            LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
            wrapper.in(Article::getId, orderedIdList);

            List<Article> allArticles = this.list(wrapper);

            // 对所有查询到的文章进行增强处理
            enrichArticleList(allArticles);

            // 创建一个映射表，以便按指定顺序组织结果
            Map<Long, Article> articleMap = allArticles.stream()
                .collect(Collectors.toMap(Article::getId, article -> article));

            // 按照Redis中的浏览顺序（时间倒序：最新在前）组织最终结果
            List<Article> result = new ArrayList<>();
            for (Long articleId : orderedIdList) {
                Article article = articleMap.get(articleId);
                if (article != null) {
                    result.add(article);
                }
            }

            return result;
        }

        return new ArrayList<>();
    }

    @Override
    public List<Article> getArticleListByAuthor(Integer authorId) {
        return getArticlesByCondition(wrapper -> wrapper.in(Article::getAuthorId, authorId));
    }

    private List<Article> getArticlesByCondition(Consumer<LambdaQueryWrapper<Article>> conditionSetter) {
        LambdaQueryWrapper<Article> wrapper = new LambdaQueryWrapper<>();
        conditionSetter.accept(wrapper);
        wrapper.orderByDesc(Article::getId);

        List<Article> list = this.list(wrapper);
        enrichArticleList(list);

        return list;
    }

    private void enrichArticleList(List<Article> articleList) {
        articleList.forEach(item -> {
            item.setViewsCount(interacionService.getViewsCount(item.getId()));
            item.setLikesCount(interacionService.getArticleLikesCount(item.getId()));
            item.setFavoritesCount(interacionService.getArticleFavoritesCount(item.getId()));
            item.setAvatar(minioUtils.getUrl(item.getAvatar()));
        });
    }
}
