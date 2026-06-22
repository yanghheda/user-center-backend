package com.rc.usercenterbackend.controller;


import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rc.usercenterbackend.common.BaseResponse;
import com.rc.usercenterbackend.common.ErrorCode;
import com.rc.usercenterbackend.common.ResultUtils;
import com.rc.usercenterbackend.exception.BusinessException;
import com.rc.usercenterbackend.model.User;
import com.rc.usercenterbackend.model.dto.UserEditDTO;
import com.rc.usercenterbackend.model.dto.UserListDTO;
import com.rc.usercenterbackend.model.dto.UserLoginDTO;
import com.rc.usercenterbackend.model.dto.UserRegisterDTO;
import com.rc.usercenterbackend.model.vo.UserListVO;
import com.rc.usercenterbackend.model.vo.UserVO;
import com.rc.usercenterbackend.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.*;

import static com.rc.usercenterbackend.constant.UserConstant.ADMIN_ROLE;
import static com.rc.usercenterbackend.constant.UserConstant.USER_LOGIN_STATE;

@Tag(name = "用户管理模块")
@RestController
@RequestMapping("/user")
@CrossOrigin(origins = "http://localhost:8000", methods = {RequestMethod.GET, RequestMethod.POST}, allowCredentials = "true")
public class UserController {

    @Resource
    private UserService userService;

    @Operation(summary = "用户注册", description = "用注册返回id")
    @PostMapping("/register")
    public BaseResponse<UserVO> register(@RequestBody UserRegisterDTO userRegisterDTO) {
        if (userRegisterDTO == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        String username = userRegisterDTO.getUsername();
        String password = userRegisterDTO.getPassword();
        String checkPassword = userRegisterDTO.getCheckPassword();
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password) || !StringUtils.hasText(password)) {
            throw new BusinessException(ErrorCode.NULL_ERROR);
        }
        UserVO userVO = userService.register(username, password, checkPassword);
        return ResultUtils.success(userVO);
    }

    @Operation(summary = "用户登录", description = "用户登录返回用户信息")
    @PostMapping("/login")
    public BaseResponse<UserVO> login(@RequestBody UserLoginDTO userLoginDTO, HttpServletRequest request) {
        if (userLoginDTO == null) {
            throw new BusinessException(ErrorCode.NULL_ERROR);
        }
        String username = userLoginDTO.getUsername();
        String password = userLoginDTO.getPassword();
        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            throw new BusinessException(ErrorCode.NULL_ERROR);
        }
        UserVO userVO = userService.login(username, password, request);
        return ResultUtils.success(userVO);
    }

    @Operation(summary = "退出登录", description = "退出登录")
    @PostMapping("/logout")
    public BaseResponse<Boolean> logout(HttpServletRequest request) {
        if (request == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR);
        }
        return ResultUtils.success(userService.Logout(request));
    }

    @Operation(summary = "查询当前用户", description = "查询当前用户")
    @GetMapping("/current")
    public BaseResponse<?> getCurrentUser(HttpServletRequest request) {
        Object userObj = request.getSession().getAttribute(USER_LOGIN_STATE);
        UserVO currentUser = (UserVO) userObj;
        if (currentUser == null) {
            return ResultUtils.fail(ErrorCode.NOT_LOGIN);
        }
        return ResultUtils.success(currentUser);
    }

    @Operation(summary = "查询用户列表", description = "根据筛选条件查询用户列表")
    @GetMapping("/list")
    public BaseResponse<Page<UserListVO>> getUserList(UserListDTO userListDTO) {
        Page<UserListVO> userList = userService.getUserList(userListDTO);
        return ResultUtils.success(userList);
    }

    @PostMapping("/edit")
    public BaseResponse<Boolean> editUser(@RequestBody UserEditDTO userEditDTO){
        userService.editUser(userEditDTO);
        return ResultUtils.success(true);
    }


    @Operation(summary = "修改用户账号状态", description = "根据userid修改用户账号状态")
    @PostMapping("/changeStatus")
    public BaseResponse<Boolean> changeUserStatus(@RequestParam String userId, @RequestParam Integer status) {
        userService.changeUserStatus(userId, status);
        return ResultUtils.success(true);
    }


    /**
     * 是否是管理员
     *
     * @param request HttpServletRequest
     * @return true ｜ false
     */
    private boolean isAdmin(HttpServletRequest request) {
        Object userObj = request.getSession().getAttribute(USER_LOGIN_STATE);
        User user = (User) userObj;
        return user != null && user.getUserRole() == ADMIN_ROLE;
    }
}
