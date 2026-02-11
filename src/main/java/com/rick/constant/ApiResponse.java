package com.rick.constant;

import lombok.Data;

@Data
public class ApiResponse<T> {
    // 状态码
    private Integer code;
    // 业务数据
    private T data;
    // 提示信息
    private String msg;

    // 私有构造器，禁止外部直接创建
    private ApiResponse() {}

    // ========== 静态工厂方法（推荐，语义清晰） ==========
    // 成功返回（带数据）
    public static <T> ApiResponse<T> success(T data) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(200);
        response.setData(data);
        response.setMsg("操作成功");
        return response;
    }

    // 成功返回（无数据）
    public static <T> ApiResponse<T> success() {
        return success(null);
    }

    // 失败返回（自定义状态码+提示）
    public static <T> ApiResponse<T> fail(Integer code, String msg) {
        ApiResponse<T> response = new ApiResponse<>();
        response.setCode(code);
        response.setMsg(msg);
        response.setData(null);
        return response;
    }

    // 失败返回（默认客户端错误 400）
    public static <T> ApiResponse<T> fail(String msg) {
        return fail(400, msg);
    }

    // 失败返回（服务端错误 500）
    public static <T> ApiResponse<T> error(String msg) {
        return fail(500, msg);
    }
}
