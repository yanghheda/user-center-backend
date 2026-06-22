package com.rc.usercenterbackend.model.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class UserRegisterDTO implements Serializable {

    private String username;
    private String password;
    private String checkPassword;
}
