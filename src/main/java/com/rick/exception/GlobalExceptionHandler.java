package com.rick.exception;

import com.rick.constant.ApiResponse;
import com.rick.constant.ResponseCode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class GlobalExceptionHandler implements ExceptionMapper<Exception> {
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @Override
    public Response toResponse(Exception e) {
        // 记录异常日志（企业级必备）
        log.error("接口调用异常", e);

        // 2. 优先处理业务异常（BizException）
        if (e instanceof BizException) {
            BizException bizEx = (BizException) e;
            return Response.ok()
                    .type(MediaType.APPLICATION_JSON)
                    .entity(ApiResponse.fail(bizEx.getCode(), bizEx.getMessage()))
                    .build();
        }
        // 3. 处理通用参数错误
        else if (e instanceof IllegalArgumentException) {
            return Response.ok()
                    .type(MediaType.APPLICATION_JSON)
                    .entity(ApiResponse.fail(ResponseCode.FAIL.getCode(), e.getMessage()))
                    .build();
        }
        // 4. 其他未捕获的系统异常
        else {
            return Response.ok()
                    .type(MediaType.APPLICATION_JSON)
                    .entity(ApiResponse.fail(ResponseCode.SERVER_ERROR.getCode(), ResponseCode.SERVER_ERROR.getMsg()))
                    .build();
        }
    }
}
