package com.example.booking.exceptions;

import com.example.booking.dtos.response.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;


import java.util.HashMap;
import java.util.Locale;
import java.util.Map;


@RestControllerAdvice
//có thể trả về JSON
public class GlobalExceptionHandler {

    @Autowired
    private MessageSource messageSource;

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        Map<String, String> response = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                response.put(error.getField(), error.getDefaultMessage()));
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    // Xử lý BookingServiceException
    @ExceptionHandler(BookingServiceException.class)
    //ErrorResponse là đối tượng chung trả về khi có lỗi
    public ResponseEntity<ErrorResponse> handleBookingServiceException(BookingServiceException ex, WebRequest request) {
        Locale locale = LocaleContextHolder.getLocale();
        String message = messageSource.getMessage(
                ex.getErrorCode().getCode(),        // key trong messages.properties
                null,                         // params nếu có
                locale
        );
//        log.error("Booking error [{}]: {}", ex.getErrorCode(), message);
        ErrorResponse response = new ErrorResponse(ex.getStatus().value(), ex.getErrorCode().getCode(), message);
        return new ResponseEntity<>(response, ex.getStatus());
    }

    // Xử lý DispatchIntegrationException
    @ExceptionHandler(DispatchIntegrationException.class)
    public ResponseEntity<ErrorResponse> handleDispatchIntegrationException(DispatchIntegrationException ex, WebRequest request) {
        Locale locale = LocaleContextHolder.getLocale();
//        log.error("Dispatch integration error [{}]: {}", ex.getErrorCode(), message);
        String message = messageSource.getMessage(
                ex.getErrorCode().getCode(),        // key trong messages.properties
                null,                         // params nếu có
                locale
        );
        ErrorResponse response = new ErrorResponse(ex.getStatus().value(), ex.getErrorCode().getCode(), message);
        return new ResponseEntity<>(response, ex.getStatus());
    }
    // messagesrc chỉ truyền code với message và dựa vaof cái locale
    // define enum error code -

    // Fallback cho Exception chung
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorResponse> handleGeneralException(Exception ex, WebRequest request) {
        Locale locale = LocaleContextHolder.getLocale();
        String message = resolveMessage("error.internal.server", null, "Internal server error", locale);
//        log.error("Unhandled exception: {}", ex.getMessage(), ex);
        ErrorResponse response = new ErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR.value(), "SERVER_ERROR", message);
        return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
    }

    // Helper: Resolve message từ MessageSource (i18n)
    private String resolveMessage(String code, Object[] args, String defaultMessage, Locale locale) {
        return messageSource.getMessage(code, args, defaultMessage, locale);
    }
}