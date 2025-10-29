package com.example.booking.exceptions;

import com.example.booking.enums.ErrorCode;
import org.springframework.http.HttpStatus;

public class DispatchIntegrationException extends BaseServiceException {
    public DispatchIntegrationException(ErrorCode errorCode) {
        super(errorCode);
    }

    public DispatchIntegrationException(ErrorCode errorCode, HttpStatus status) {
        super(errorCode, status);
    }
}
