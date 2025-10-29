package com.example.booking.exceptions;

import com.example.booking.enums.ErrorCode;
import org.springframework.http.HttpStatus;

public abstract class BaseServiceException extends RuntimeException {

    private final ErrorCode errorCode;
    private final HttpStatus status;

    // Constructor không có status (sử dụng BAD_REQUEST mặc định)
    public BaseServiceException(ErrorCode errorCode) {
        this(errorCode, HttpStatus.BAD_REQUEST);
    }

    public BaseServiceException(ErrorCode errorCode, HttpStatus status) {
        this.errorCode = errorCode;
        this.status = status;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
    public HttpStatus getStatus() {
        return status;
    }
}
