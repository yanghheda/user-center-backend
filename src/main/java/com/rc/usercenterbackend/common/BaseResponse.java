package com.rc.usercenterbackend.common;

import lombok.Data;

import java.io.Serializable;

@Data
public class BaseResponse<T> implements Serializable {

    private int code;

    private T data;

    private String message;

    private Boolean success;

    public BaseResponse(int code, T data, String message, Boolean success) {
        this.code = code;
        this.data = data;
        this.message = message;
        this.success = success;
    }
    public BaseResponse(int code, T data, String message) {
        this(code,data,message,true);
    }
    public BaseResponse(ErrorCode errorCode) {
        this(errorCode.getCode(),null,errorCode.getMessage(),false);
    }
}
