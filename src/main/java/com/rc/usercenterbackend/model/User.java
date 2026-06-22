package com.rc.usercenterbackend.model;

import com.baomidou.mybatisplus.annotation.*;

import java.util.Date;
import lombok.Data;

/**
 * 用户中心-用户表
 * {@code @TableName} user
 */
@TableName(value ="user")
@Data
public class User {
    /**
     * 主键ID（分布式推荐雪花ID，自增仅演示）
     */
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户业务ID
     */
    @TableField(fill = FieldFill.INSERT)
    private String userId;

    /**
     * 用户名（登录账号，唯一）
     */
    private String username;

    /**
     * 用户昵称
     */
    private String nickname;

    /**
     * 密码（加密存储，如BCrypt）
     */
    private String password;

    /**
     * 手机号（支持国际号码）
     */
    private String phone;

    /**
     * 邮箱
     */
    private String email;

    /**
     * 头像URL
     */
    private String avatar;

    /**
     * 性别：0-未知 1-男 2-女
     */
    private Integer gender;

    /**
     * 生日
     */
    private Date birthday;

    /**
     * 账号状态：0-禁用 1-正常 2-锁定
     */
    private Integer status;

    /**
     * 用户类型：0-超级管理员 1-普通用户 2-管理员
     */
    private Integer userRole;

    /**
     * 第三方登录唯一标识（微信/QQ等）
     */
    private String openId;

    /**
     * 最后登录时间
     */
    private Date lastLoginTime;

    /**
     * 最后登录IP
     */
    private String lastLoginIp;

    /**
     * 删除标识：0-未删除 1-已删除（软删除）
     */
    @TableLogic
    private Integer isDeleted;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}