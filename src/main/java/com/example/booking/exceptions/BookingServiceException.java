package com.example.booking.exceptions;

import com.example.booking.enums.ErrorCode;
import org.springframework.http.HttpStatus;

public class BookingServiceException extends BaseServiceException {

    public BookingServiceException(ErrorCode errorCode) {
        super(errorCode);
    }

    public BookingServiceException(ErrorCode errorCode, HttpStatus status) {
        super(errorCode, status);
    }
}
