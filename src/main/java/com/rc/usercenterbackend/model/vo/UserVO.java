package com.rc.usercenterbackend.model.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import lombok.Data;

import java.util.Date;

@Data
public class UserVO {

    /**
     * 用户业务ID
     */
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
     * 最后登录时间
     */
    private Date lastLoginTime;

    /**
     * 最后登录IP
     */
    private String lastLoginIp;


    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新时间
     */
    private Date updateTime;
}
