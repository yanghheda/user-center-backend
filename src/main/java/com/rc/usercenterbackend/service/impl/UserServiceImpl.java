package com.rc.usercenterbackend.service.impl;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.rc.usercenterbackend.common.ErrorCode;
import com.rc.usercenterbackend.exception.BusinessException;
import com.rc.usercenterbackend.model.User;
import com.rc.usercenterbackend.model.dto.UserEditDTO;
import com.rc.usercenterbackend.model.dto.UserListDTO;
import com.rc.usercenterbackend.model.vo.UserListVO;
import com.rc.usercenterbackend.model.vo.UserVO;
import com.rc.usercenterbackend.service.UserService;
import com.rc.usercenterbackend.mapper.UserMapper;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static com.rc.usercenterbackend.constant.UserConstant.USER_LOGIN_STATE;

/**
 * @author ruicheng
 * {@code @description} 针对表【user(用户中心-用户表)】的数据库操作Service实现
 * {@code @createDate} 2026-05-29 23:18:15
 */
@Service
@Slf4j
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService {

    private static final BCryptPasswordEncoder PASSWORD_ENCODER = new BCryptPasswordEncoder();

    @Resource
    private UserMapper userMapper;


    private static final String BASIC_USERNAME_REGEX = "^[a-zA-Z0-9_]{3,16}$";


    @Override
    public UserVO register(String username, String password, String checkPassword) {

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password) || !StringUtils.hasText(checkPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        if (username.length() < 4) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        if (password.length() < 8 || checkPassword.length() < 8) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        Matcher matcher = Pattern.compile(BASIC_USERNAME_REGEX).matcher(username);
        if (!matcher.find()) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        if (!password.equals(checkPassword)) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        long count = userMapper.selectCount(queryWrapper);
        if (count > 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        String encodePassword = PASSWORD_ENCODER.encode(password);

        User user = new User();
        user.setUsername(username);
        user.setPassword(encodePassword);
        boolean result = this.save(user);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR);
        }
        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        return userVO;
    }

    @Override
    public UserVO login(String username, String password, HttpServletRequest request) {

        if (!StringUtils.hasText(username) || !StringUtils.hasText(password)) {
            return null;
        }

        if (username.length() < 4) {
            return null;
        }
        if (password.length() < 8) {
            return null;
        }

        Matcher matcher = Pattern.compile(BASIC_USERNAME_REGEX).matcher(username);
        if (!matcher.find()) {
            return null;
        }

        QueryWrapper<User> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("username", username);
        User user = userMapper.selectOne(queryWrapper);
        if (user == null) {
            log.info("user login failed, userAccount cannot match password");
            return null;
        }
        if (!PASSWORD_ENCODER.matches(password, user.getPassword())) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        UserVO userVO = new UserVO();
        BeanUtils.copyProperties(user, userVO);
        // 记录登录态
        request.getSession().setAttribute(USER_LOGIN_STATE, userVO);

        return userVO;
    }


    /**
     * 退出登录
     *
     * @param request HttpServletRequest
     */
    @Override
    public Boolean Logout(HttpServletRequest request) {
        request.getSession().removeAttribute(USER_LOGIN_STATE);
        return true;
    }

    /**
     * 获取用户列表
     *
     * @param dto UserListDTO
     * @return Page<User>
     */
    @Override
    public Page<UserListVO> getUserList(UserListDTO dto) {
        Page<User> page = new Page<>(dto.getPageNum(), dto.getPageSize());
        LambdaQueryWrapper<User> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(StringUtils.hasText(dto.getUsername()), User::getUsername, dto.getUsername());
        wrapper.like(StringUtils.hasText(dto.getNickname()), User::getNickname, dto.getNickname());
        wrapper.eq(StringUtils.hasText(dto.getPhone()), User::getPhone, dto.getPhone());
        wrapper.eq(StringUtils.hasText(dto.getEmail()), User::getEmail, dto.getEmail());
        wrapper.eq(dto.getGender() != null, User::getGender, dto.getGender());
        wrapper.eq(dto.getUserRole() != null, User::getUserRole, dto.getUserRole());
        wrapper.eq(dto.getStatus() != null, User::getStatus, dto.getStatus());

        Page<User> userPage = this.page(page,wrapper);
        Page<UserListVO> userVOPage = new Page<>();
        BeanUtils.copyProperties(userPage,userVOPage);
        userVOPage.setRecords(
                userPage.getRecords().stream().map(user -> {
                    UserListVO vo = new UserListVO();
                    BeanUtils.copyProperties(user, vo);
                    return vo;
                }).toList()
        );
        return userVOPage;
    }

    @Override
    public void editUser(UserEditDTO dto) {

        boolean exists = this.lambdaQuery()
                .eq(User::getUserId, dto.getUserId())
                .exists();
        if (!exists) {
            throw new BusinessException(ErrorCode.NOT_USER);
        }

        this.lambdaUpdate()
                .eq(User::getUserId,dto.getUserId())
                .set(StringUtils.hasText(dto.getNickname()),User::getNickname,dto.getNickname())
                .set(StringUtils.hasText(dto.getPhone()),User::getPhone,dto.getPhone())
                .set(StringUtils.hasText(dto.getEmail()), User::getEmail, dto.getEmail())
                .set(dto.getUserRole()!= null,User::getUserRole,dto.getUserRole())
                .update();

    }

    @Override
    public void changeUserStatus(String userId, Integer status) {
        boolean exists = this.lambdaQuery()
                .eq(User::getUserId, userId)
                .exists();
        if (!exists) {
            throw new BusinessException(ErrorCode.NOT_USER);
        }

        if(!StringUtils.hasText(userId) || status == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }

        this.lambdaUpdate()
                .eq(User::getUserId,userId)
                .set(User::getStatus,status)
                .update();
    }
}




