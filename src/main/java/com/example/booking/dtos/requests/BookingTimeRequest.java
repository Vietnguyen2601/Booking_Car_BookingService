package com.example.booking.dtos.requests;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public class BookingTimeRequest {
    @NotBlank(message = "{booking.customerId.required}")
    private String customerId;  // Khớp với code hiện tại (customerId thay vì userId)

    @NotNull(message = "{booking.startLatitude.required}")
    @Min(value = -90, message = "{booking.latitude.invalid}")
    private Double startLatitude;

    @NotNull(message = "{booking.startLongitude.required}")
    @Min(value = -180, message = "{booking.longitude.invalid}")
    private Double startLongitude;

    @NotNull(message = "{booking.endLatitude.required}")
    @Min(value = -90, message = "{booking.latitude.invalid}")
    private Double endLatitude;

    @NotNull(message = "{booking.endLongitude.required}")
    @Min(value = -180, message = "{booking.longitude.invalid}")
    private Double endLongitude;

    @NotBlank(message = "{booking.pickupLocation.required}")
    private String pickupLocation;

    @NotBlank(message = "{booking.dropOffLocation.required}")
    private String dropOffLocation;

    @NotNull(message = "{booking.vehicleType.required}")
    @Min(value = 1, message = "{booking.vehicleType.invalid}")
    private Long vehicleType;

    @NotBlank(message = "{booking.paymentMethod.required}")
    private String paymentMethod;

    @NotNull(message = "{booking.scheduledTime.required}")
    @Future(message = "{booking.scheduledTime.future}")  // Phải sau hiện tại
    private LocalDateTime scheduledTime;  // Mới: Thời gian hẹn

    public BookingTimeRequest() {
    }

    public BookingTimeRequest(String customerId, Double startLatitude, Double startLongitude, Double endLatitude, Double endLongitude, String pickupLocation, String dropOffLocation, Long vehicleType, LocalDateTime scheduledTime) {
        this.customerId = customerId;
        this.startLatitude = startLatitude;
        this.startLongitude = startLongitude;
        this.endLatitude = endLatitude;
        this.endLongitude = endLongitude;
        this.pickupLocation = pickupLocation;
        this.dropOffLocation = dropOffLocation;
        this.vehicleType = vehicleType;
        this.scheduledTime = scheduledTime;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public Double getStartLatitude() {
        return startLatitude;
    }

    public void setStartLatitude(Double startLatitude) {
        this.startLatitude = startLatitude;
    }

    public Double getStartLongitude() {
        return startLongitude;
    }

    public void setStartLongitude(Double startLongitude) {
        this.startLongitude = startLongitude;
    }

    public Double getEndLatitude() {
        return endLatitude;
    }

    public void setEndLatitude(Double endLatitude) {
        this.endLatitude = endLatitude;
    }

    public Double getEndLongitude() {
        return endLongitude;
    }

    public void setEndLongitude(Double endLongitude) {
        this.endLongitude = endLongitude;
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

    public Long getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(Long vehicleType) {
        this.vehicleType = vehicleType;
    }

    public LocalDateTime getScheduledTime() {
        return scheduledTime;
    }

    public void setScheduledTime(LocalDateTime scheduledTime) {
        this.scheduledTime = scheduledTime;
    }
}
