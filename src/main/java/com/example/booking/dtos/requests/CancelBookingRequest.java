package com.example.booking.dtos.requests;

public class CancelBookingRequest {

    private Long bookingId;

    private String reason;

    public CancelBookingRequest() {
    }

    public CancelBookingRequest(Long bookingId, String reason) {
        this.bookingId = bookingId;
        this.reason = reason;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }
}
