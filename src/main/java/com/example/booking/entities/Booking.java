package com.example.booking.entities;

import com.example.booking.enums.BookingStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.text.DecimalFormat;
import java.time.LocalDateTime;

@Entity(name = "booking")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long bookingId;

    private String customerId;

    private Long driverId;

    private Long vehicleId;

    private Double startLatitude;

    private Double startLongitude;

    private Double endLatitude;

    private Double endLongitude;

    private String pickupLocation;

    private String dropOffLocation;

    private String  bookingTime;

    private BookingStatus status;

    private Long paymentId;

    private LocalDateTime createdAt;

    private Long cancellationId;

    // Constructor mặc định
    public Booking() {
    }

    // Constructor đầy đủ tham số
    public Booking(Long bookingId, String customerId, Long driverId, Long vehicleId,
                   Double startLatitude, Double startLongitude,
                   Double endLatitude, Double endLongitude,
                   String pickupLocation, String dropOffLocation,
                   String bookingTime, BookingStatus status,
                   Long paymentId, LocalDateTime createdAt, Long cancellationId) {
        this.bookingId = bookingId;
        this.customerId = customerId;
        this.driverId = driverId;
        this.vehicleId = vehicleId;
        this.startLatitude = startLatitude;
        this.startLongitude = startLongitude;
        this.endLatitude = endLatitude;
        this.endLongitude = endLongitude;
        this.pickupLocation = pickupLocation;
        this.dropOffLocation = dropOffLocation;
        this.bookingTime = bookingTime;
        this.status = status;
        this.paymentId = paymentId;
        this.createdAt = createdAt;
        this.cancellationId = cancellationId;
    }

    // Getter & Setter
    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropOffLocation() {
        return dropOffLocation;
    }

    public void setDropOffLocation(String dropOffLocation) {
        this.dropOffLocation = dropOffLocation;
    }

    public String getBookingTime() {
        return bookingTime;
    }

    public void setBookingTime(String bookingTime) {
        this.bookingTime = bookingTime;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public void setStatus(BookingStatus status) {
        this.status = status;
    }

    public Long getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(Long paymentId) {
        this.paymentId = paymentId;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public Long getCancellationId() {
        return cancellationId;
    }

    public void setCancellationId(Long cancellationId) {
        this.cancellationId = cancellationId;
    }

    // Hàm định dạng ID
    public static String formatBookingId(Long sequenceValue) {
        DecimalFormat decimalFormat = new DecimalFormat("B000");
        return decimalFormat.format(sequenceValue);
    }
}