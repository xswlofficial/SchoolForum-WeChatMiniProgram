package com.xcx.article.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xcx.article.entity.Article;
import com.xcx.article.service.IArticleService;
import com.xcx.article.service.InteracionService;
import com.xcx.article.vo.ArticleQuery;
import com.xcx.common.filter.SensitiveWordFilter;
import com.xcx.common.utils.JwtUtil;
import com.xcx.common.vo.Result;
import com.xcx.file.utils.MinioUtils;
import com.xcx.user.entity.User;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * <p>
 * 前端控制器
 * </p>
 *
 * @author xswl
 * @since 12:20:11
 */
@Tag(name = "文章管理", description = "文章管理接口")
@RestController
@RequestMapping("/article")
public class ArticleController {

    @Autowired
    private IArticleService articleService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private SensitiveWordFilter sensitiveWordFilter;

    @Operation(summary = "发布文章")
    @PostMapping
    public Result<Article> addArticle(@RequestBody Article article, @RequestHeader("Authorization") String token) {
        if (article.getTitle() != null) {
            article.setTitle(sensitiveWordFilter.filter(article.getTitle()));
        }
        if (article.getDetails() != null) {
            article.setDetails(sensitiveWordFilter.filter(article.getDetails()));
        }

        User user = jwtUtil.parseJwt(token, User.class);
        article.setAvatar(user.getAvatar());
        article.setAuthorId(user.getId());
        article.setAuthorName(user.getUsername());
        articleService.save(article);
        return Result.success(article);
    }

    @Autowired
    private MinioUtils minioUtils;

    @Operation(summary = "分页查询文章列表")
    @GetMapping("/list")
    public Result<Map<String, Object>> getArticleList(ArticleQuery param) {
        Page<Article> page = articleService.getArticleList(param);
        List<Article> records = page.getRecords().stream().peek(item -> {
            item.setAvatar(minioUtils.getUrl(item.getAvatar()));
            item.setViewsCount(interacionService.getViewsCount(item.getId()));
            item.setLikesCount(interacionService.getArticleLikesCount(item.getId()));
            item.setFavoritesCount(interacionService.getArticleFavoritesCount(item.getId()));
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("rows", records);
        data.put("total", page.getTotal());
        return Result.success(data);
    }

    @Autowired
    private InteracionService interacionService;

    @Operation(summary = "根据id查询文章详情")
    @GetMapping("/{id}")
    public Result<Article> getArticleById(@PathVariable Long id,
                                          @RequestHeader("Authorization") String token) {
        User user = jwtUtil.parseJwt(token, User.class);

        Article article = articleService.getById(id);
        if (article == null) {
            return Result.fail(20006, "文章不存在或已被删除");
        }

        //阅读数计数
        interacionService.viewsCount(id, user.getId());

        //获取阅读数
        HashMap<String, Object> other = new HashMap<>();
        other.put("viewsCount", interacionService.getViewsCount(id));
        other.put("isFollow", interacionService.isFollow(article.getAuthorId(), user.getId()));
        article.setOther(other);

        article.setAvatar(minioUtils.getUrl(article.getAvatar()));

        //替换文章详情中的图片URL
        if (article.getDetails() != null) {
            article.setDetails(replaceImageUrls(article.getDetails()));
        }

        return Result.success(article);
    }

    //替换HTML中的图片URL为可访问的预签名URL
    private String replaceImageUrls(String html) {
        if (html == null || html.isEmpty()) {
            return html;
        }
        //匹配MinIO URL: http://192.168.x.x:9000/xxx.png?xxx
        //提取文件名（不含查询参数）
        java.util.regex.Pattern pattern = java.util.regex.Pattern.compile("src=[\"'](https?://[^\"']+/([^/?\"]+))");
        java.util.regex.Matcher matcher = pattern.matcher(html);
        StringBuffer sb = new StringBuffer();
        while (matcher.find()) {
            String fileName = matcher.group(2);
            //去掉查询参数，只保留文件名
            if (fileName.contains("?")) {
                fileName = fileName.substring(0, fileName.indexOf("?"));
            }
            String newUrl = minioUtils.getUrl(fileName);
            //使用quoteReplacement避免URL编码问题
            matcher.appendReplacement(sb, java.util.regex.Matcher.quoteReplacement("src=\"" + newUrl + "\""));
        }
        matcher.appendTail(sb);
        return sb.toString();
    }

    @Operation(summary = "查询收藏夹列表")
    @GetMapping("/favorite/list")
    public Result<List<Article>> getFavoriteList(@RequestParam("userId") Integer userId) {
        List<Article> list = articleService.getFavoriteList(userId);
        return Result.success(list);
    }

    @Operation(summary = "查询赞过列表")
    @GetMapping("/likes/list")
    public Result<List<Article>> getLikesList(@RequestParam("userId") Integer userId) {
        List<Article> list = articleService.getLikesList(userId);
        return Result.success(list);
    }

    @Operation(summary = "查询浏览历史列表")
    @GetMapping("/views/list")
    public Result<List<Article>> getViewsList(@RequestParam("userId") Integer userId) {
        List<Article> list = articleService.getViewsList(userId);
        return Result.success(list);
    }

    @Operation(summary = "查询用户分享列表")
    @GetMapping("/author/list")
    public Result<List<Article>> getArticleListByAuthor(@RequestParam("authorId") Integer authorId) {
        List<Article> list = articleService.getArticleListByAuthor(authorId);
        return Result.success(list);
    }

    @Operation(summary = "删除文章")
    @DeleteMapping("/{id}")
    public Result<List<Article>> deleteArticle(@PathVariable Integer id) {
        articleService.removeById(id);
        return Result.success();
    }
}
