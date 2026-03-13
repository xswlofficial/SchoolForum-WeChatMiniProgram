package com.xcx.article.controller;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.xcx.article.entity.Comment;
import com.xcx.article.service.ICommentService;
import com.xcx.common.filter.SensitiveWordFilter;
import com.xcx.common.vo.Result;
import com.xcx.file.utils.MinioUtils;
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
@Tag(name = "评论功能")
@RestController
@RequestMapping("/comment")
public class CommentController {
    @Autowired
    private ICommentService commentService;

    @Autowired
    private SensitiveWordFilter sensitiveWordFilter;

    @Operation(summary = "发表评论")
    @PostMapping
    public Result<Object> addComment(@RequestBody Comment comment) {
        if (comment.getComment() != null) {
            comment.setComment(sensitiveWordFilter.filter(comment.getComment()));
        }

        commentService.save(comment);
        return Result.success();
    }

    @Autowired
    private MinioUtils minioUtils;

    @Operation(summary = "分页查询评论列表")
    @GetMapping("/list")
    public Result<Map<String, Object>> getCommentList(@RequestParam("articleId") Long articleId,
                                                      @RequestParam("pageNo") Long pageNo,
                                                      @RequestParam("pageSize") Long pageSize) {
        Page<Comment> commentPage = new Page<>(pageNo, pageSize);

        LambdaQueryWrapper<Comment> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(Comment::getArticleId, articleId);
        wrapper.orderByDesc(Comment::getId);

        commentService.page(commentPage, wrapper);

        List<Comment> commentList = commentPage.getRecords().stream().peek(item -> item.setAvatar(minioUtils.getUrl(item.getAvatar()))).toList();

        Map<String, Object> data = new HashMap<>();
        data.put("total", commentPage.getTotal());
        data.put("rows", commentList);

        return Result.success(data);
    }

    @Operation(summary = "删除评论")
    @DeleteMapping("/{id}")
    public Result<Object> deleteComment(@PathVariable Integer id, @RequestParam("userId") Integer userId) {
        Comment comment = commentService.getById(id);
        if (comment == null) {
            return Result.fail(20005, "评论不存在");
        }
        if (!comment.getAuthorId().equals(userId)) {
            return Result.fail(20004, "权限不足，只能删除自己的评论");
        }
        commentService.removeById(id);
        return Result.success();
    }
}
