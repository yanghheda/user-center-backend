package com.rc.usercenterbackend.service;

import java.util.Date;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.rc.usercenterbackend.model.User;
import com.rc.usercenterbackend.model.dto.UserListDTO;
import com.rc.usercenterbackend.model.vo.UserListVO;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;


@SpringBootTest
class UserServiceTest {

    @Resource
    private UserService userService;
    private static final BCryptPasswordEncoder PASSWORD_ENCODER = new BCryptPasswordEncoder();

    @Test
    public void testAddUser() {
        User user = new User();
        user.setUsername("mamba");
        user.setNickname("rc");
        user.setPassword("123");
        user.setPhone("1234");
        user.setEmail("sdsd");
        user.setAvatar("sdsd");
        user.setGender(1);
        user.setBirthday(new Date());
        user.setStatus(1);
        user.setUserRole(1);
        user.setLastLoginTime(new Date());
        user.setIsDeleted(0);
        user.setCreateTime(new Date());
        user.setUpdateTime(new Date());

        boolean result = userService.save(user);
        System.out.println(user.getId());
        Assertions.assertTrue(result);

    }

    @Test
    public void testRegister() {
//        String username = "yang";
//        String password = "";
//        String checkPassword = "123456";
//        long result = userService.register(username, password, checkPassword);
//        Assertions.assertEquals(-1, result);
//        username = "rc";
//        result = userService.register(username, password, checkPassword);
//        Assertions.assertEquals(-1, result);
//        username = "yang";
//        password = "123456";
//        result = userService.register(username, password, checkPassword);
//        Assertions.assertEquals(-1,result);
//        username = "ya ng";
//        password = "12345678";
//        result = userService.register(username, password, checkPassword);
//        Assertions.assertEquals(-1, result);
//        checkPassword = "123456789";
//        result = userService.register(username, password, checkPassword);
//        Assertions.assertEquals(-1,result);
//        username = "mamba";
//        checkPassword = "12345678";
//        result = userService.register(username, password, checkPassword);
//        Assertions.assertEquals(-1, result);
//        username = "yang";
//        result = userService.register(username, password, checkPassword);
//        Assertions.assertTrue(result > 0);




    }

    @Test
    public void testBCrypt() {
        String password = PASSWORD_ENCODER.encode("12345678");
        System.out.println(password);
    }

    @Test
    public void testUserList() {
        UserListDTO userListDTO = new UserListDTO();


        Page<UserListVO> userList = userService.getUserList(userListDTO);
        System.out.println(userList);
    }


}