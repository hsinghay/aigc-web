package com.aigcweb.exception;

import lombok.Getter;

import java.io.Serializable;

@Getter
public class BusinessException extends RuntimeException implements Serializable {

    private static final long serialVersionUID = -1373787953387860551L;
    /**
     * 错误码
     */
    private final int code;

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }

    public BusinessException(ErrorCode errorCode, String message) {
        super(message);
        this.code = errorCode.getCode();
    }

}
