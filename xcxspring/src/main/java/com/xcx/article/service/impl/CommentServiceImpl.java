package com.xcx.article.service.impl;

import com.xcx.article.entity.Comment;
import com.xcx.article.mapper.CommentMapper;
import com.xcx.article.service.ICommentService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author xswl
 * @since 12:20:11
 */
@Service
public class CommentServiceImpl extends ServiceImpl<CommentMapper, Comment> implements ICommentService {

}
