package com.xcx.user.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * <p>
 * 
 * </p>
 *
 * @author xswl
 * @since 12:21:40
 */
@Data
@TableName("m_user")
public class User implements Serializable {

    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

    /**
     * ADMIN-管理员用户，USER-普通用户
     */
    private String type;

    /**
     * 微信用户则有该值
     */
    private String openid;

    /**
     * 用户名
     */
    private String username;

    /**
     * 密码
     */
    private String password;

    /**
     * 学院
     */
    private String school;

    /**
     * 性别
     */
    private String sex;

    /**
     * 手机号码
     */
    private String phone;

    /**
     * 到期日
     */
    private Date expireDate;

    /**
     * 用户等级
     */
    private String level;

    /**
     * 创建时间
     */
    private Date fcd;

    /**
     * 最后更新时间
     */
    private Date lud;

    /**
     * 头像地址
     */
    private String avatar;

    @TableField(exist = false)
    private String avatarUrl;
}
