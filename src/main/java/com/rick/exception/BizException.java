package com.rick.exception;

import com.rick.constant.ResponseCode;
import lombok.Getter;

@Getter
public class BizException  extends RuntimeException {
    // 业务错误码（与统一返回体的 code 对应）
    private final Integer code;

    // 构造器1：自定义错误码+提示
    public BizException(Integer code, String message) {
        super(message); // 继承 RuntimeException 的 message
        this.code = code;
    }

    // 构造器2：快速传入错误码枚举（推荐，避免硬编码）
    public BizException(ResponseCode responseCode) {
        super(responseCode.getMsg());
        this.code = responseCode.getCode();
    }
}
