package com.rc.usercenterbackend.model.dto;

import lombok.Data;

@Data
public class UserListDTO {

    private String username;
    private String nickname;
    private String phone;
    private String email;

    private Integer gender;
    private Integer userRole;
    private Integer status;

    private Integer pageNum = 1;
    private Integer pageSize = 10;
}
