package com.dingzk.smartbi.exception;

import com.dingzk.smartbi.common.BaseResponse;
import com.dingzk.smartbi.common.ErrorCode;
import com.dingzk.smartbi.utils.RespUtils;
import io.swagger.v3.oas.annotations.Hidden;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
@Hidden
public class GlobalExceptionHandler {

    @ExceptionHandler(exception = {BusinessException.class})
    public BaseResponse<?> handleBusinessException(BusinessException e) {
        log.error("BusinessException: {}", e.getMessage());
        return RespUtils.error(e.getCode(), e.getMessage());
    }

    @ExceptionHandler(exception = {RuntimeException.class})
    public BaseResponse<?> handleRuntimeException(RuntimeException e) {
        log.error("RuntimeException: {}", e.getMessage());
        return RespUtils.error(ErrorCode.SYSTEM_ERROR);
    }
}