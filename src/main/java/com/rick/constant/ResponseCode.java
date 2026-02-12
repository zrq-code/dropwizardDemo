package com.rick.constant;

import lombok.Getter;

@Getter
public enum ResponseCode {
    // 通用成功/失败
    SUCCESS(200, "操作成功"),
    FAIL(400, "操作失败"),
    // 业务错误（用户模块）
    USER_ID_ILLEGAL(40001, "用户ID必须为正整数"),
    USER_NOT_FOUND(40002, "用户不存在"),
    USER_EXIST(40003,"用户已存在"),
    // 系统错误
    SERVER_ERROR(500, "服务器内部错误");

    private final Integer code;
    private final String msg;

    ResponseCode(Integer code, String msg) {
        this.code = code;
        this.msg = msg;
    }

    // 扩展：快速构建失败响应
    public <T> ApiResponse<T> toResponse() {
        return ApiResponse.fail(this.code, this.msg);
    }
}
