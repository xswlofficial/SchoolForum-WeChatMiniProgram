package com.xcx.article.controller;

import com.xcx.article.service.InteracionService;
import com.xcx.common.vo.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@Tag(name = "互动操作管理", description = "互动操作管理接口")
@RestController
@RequestMapping("/interaction")
public class InteractionController {
    @Autowired
    InteracionService interacionService;

    @Operation(summary = "关注")
    @PostMapping("/follow")
    public Result<Object> follow(@RequestParam("authorId") Integer authorId,
                                 @RequestParam("userId") Integer userId) {
        interacionService.follow(authorId, userId);
        return Result.success();
    }

    @Operation(summary = "取消关注")
    @DeleteMapping("/unfollow")
    public Result<Object> unfollow(@RequestParam("authorId") Integer authorId,
                                   @RequestParam("userId") Integer userId) {
        interacionService.unfollow(authorId, userId);
        return Result.success();
    }

    @Operation(summary = "点赞")
    @PostMapping("/like")
    public Result<Object> like(@RequestParam("articleId") Long articleId,
                               @RequestParam("authorId") Integer authorId,
                               @RequestParam("userId") Integer userId) {
        interacionService.like(articleId, authorId, userId);
        return Result.success(interacionService.getInteraction(articleId, userId));
    }

    @Operation(summary = "取消点赞")
    @DeleteMapping("/unlike")
    public Result<Object> unlike(@RequestParam("articleId") Long articleId,
                                 @RequestParam("authorId") Integer authorId,
                                 @RequestParam("userId") Integer userId) {
        interacionService.unlike(articleId, authorId, userId);
        return Result.success(interacionService.getInteraction(articleId, userId));
    }

    @Operation(summary = "获取文章互动数据")
    @GetMapping("/article")
    public Result<Object> getInteractionByArticle(@RequestParam("articleId") Long articleId,
                                                  @RequestParam("userId") Integer userId) {
        Map<String, Object> interaction = interacionService.getInteraction(articleId, userId);
        return Result.success(interaction);
    }

    @Operation(summary = "收藏")
    @PostMapping("/favorite")
    public Result<Object> favorite(@RequestParam("articleId") Long articleId,
                                   @RequestParam("userId") Integer userId) {
        interacionService.favorite(articleId, userId);
        return Result.success(interacionService.getInteraction(articleId, userId));
    }

    @Operation(summary = "取消收藏")
    @DeleteMapping("/unfavorite")
    public Result<Object> unfavorite(@RequestParam("articleId") Long articleId,
                                     @RequestParam("userId") Integer userId) {
        interacionService.unfavorite(articleId, userId);
        return Result.success(interacionService.getInteraction(articleId, userId));
    }

    @Operation(summary = "获取用户成就")
    @GetMapping("/user")
    public Result<Object> getUserAchieve(@RequestParam("userId") Integer userId) {
        Map<String, Object> interaction = interacionService.getUserAchieve(userId);
        return Result.success(interaction);
    }
}
