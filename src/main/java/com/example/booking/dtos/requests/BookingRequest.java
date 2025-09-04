package com.example.booking.dtos.requests;

import lombok.*;

public class BookingRequest {

    private Long userId;

    private String pickupLocation;

    private String dropOffLocation;

    private String vehicleType;

    private String paymentMethod;

    public BookingRequest() {

    }

    public BookingRequest(Long userId, String pickupLocation, String dropOffLocation,
                          String vehicleType, String paymentMethod) {
        this.userId = userId;
        this.pickupLocation = pickupLocation;
        this.dropOffLocation = dropOffLocation;
        this.vehicleType = vehicleType;
        this.paymentMethod = paymentMethod;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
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

    public String getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(String vehicleType) {
        this.vehicleType = vehicleType;
    }

    public String getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(String paymentMethod) {
        this.paymentMethod = paymentMethod;
    }
}
