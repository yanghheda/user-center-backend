package com.rc.usercenterbackend.model.dto;

import lombok.Data;

@Data
public class UserEditDTO {
    private String userId;
    private String nickname;
    private String phone;
    private String email;
    private Integer userRole;
}
