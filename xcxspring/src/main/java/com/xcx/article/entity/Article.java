package com.xcx.article.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.Map;

/**
 * <p>
 * 
 * </p>
 *
 * @author xswl
 * @since 12:20:11
 */
@Data
@TableName("m_article")
public class Article implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    /**
     * 标题
     */
    private String title;

    /**
     * 详情
     */
    private String details;

    /**
     * 分类
     */
    private Integer categoryId;

    /**
     * 作者id
     */
    private Integer authorId;

    /**
     * 作者名
     */
    private String authorName;

    private String avatar;

    /**
     * 逻辑删除状态
     */
    private Integer deleted;

    /**
     * 创建日期
     */
    private Date fcd;

    /**
     * 最后修改日期
     */
    private Date lud;

    @TableField(exist = false)
    private Map<String, Object> other;

    @TableField(exist = false)
    private Long viewsCount;

    @TableField(exist = false)
    private Long likesCount;

    @TableField(exist = false)
    private Long favoritesCount;
}
