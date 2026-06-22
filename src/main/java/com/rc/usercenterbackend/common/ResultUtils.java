package com.rc.usercenterbackend.common;

public class ResultUtils {
    public static <T> BaseResponse<T> success(T data) {
        return new BaseResponse<>(0, data, "ok", true);
    }

    public static BaseResponse fail(ErrorCode errorCode) {
        return new BaseResponse<>(errorCode);
    }

}
