package com.example.booking.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity(name = "cancel_log")
public class CancelLog {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long cancellationId;

    private Long bookingId;

    private String reason;

    private LocalDateTime cancelDate;

    public CancelLog() {
    }

    public CancelLog(Long cancellationId, Long bookingId, String reason, LocalDateTime cancelDate) {
        this.cancellationId = cancellationId;
        this.bookingId = bookingId;
        this.reason = reason;
        this.cancelDate = cancelDate;
    }

    public Long getCancellationId() {
        return cancellationId;
    }

    public void setCancellationId(Long cancellationId) {
        this.cancellationId = cancellationId;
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

    public LocalDateTime getCancelDate() {
        return cancelDate;
    }

    public void setCancelDate(LocalDateTime cancelDate) {
        this.cancelDate = cancelDate;
    }
}
