package com.example.booking.enums;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
public enum ErrorCode {

    BOOKING_FAILD("BOOKING_003"),
    CONNECT_DISPATCH_FAILD("DISPATCH_001"),
    INVALID_DISPATH_RESPONSE("DISPATCH_002");

    private final String code;

    ErrorCode(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
