package com.rc.usercenterbackend.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rc.usercenterbackend.model.User;
import com.baomidou.mybatisplus.extension.service.IService;
import com.rc.usercenterbackend.model.dto.UserEditDTO;
import com.rc.usercenterbackend.model.dto.UserListDTO;
import com.rc.usercenterbackend.model.vo.UserListVO;
import com.rc.usercenterbackend.model.vo.UserVO;
import jakarta.servlet.http.HttpServletRequest;

/**
* @author ruicheng
* {@code @description} 针对表【user(用户中心-用户表)】的数据库操作Service
* {@code @createDate} 2026-05-29 23:18:15
 */
public interface UserService extends IService<User> {


    /**
     * 用户注册
     * @param userAccount 用户账户
     * @param userPassword 用户密码
     * @param checkPassword 确认密码
     * @return 新用户 id
     */
    UserVO register(String userAccount, String userPassword, String checkPassword);

    /**
     * 用户登录
     *
     * @param username 用户名
     * @param password 密码
     * @param request HttpServletRequest
     * @return 用户信息
     */
    UserVO login(String username, String password, HttpServletRequest request);


    /**
     * 退出登录
     * @param request HttpServletRequest
     *
     */
    Boolean Logout(HttpServletRequest request);

    /**
     * 获取用户列表
     * @param dto UserListDTO
     * @return Page<User>
     */
    Page<UserListVO> getUserList(UserListDTO dto);

    /**
     * 编辑用户
     * @param dto 编辑用户dto
     */
    void editUser(UserEditDTO dto);

    void changeUserStatus(String userId, Integer status);
}
