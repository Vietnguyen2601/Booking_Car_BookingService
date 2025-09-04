package com.example.booking.dtos.response;

public class BookingResponse {

    private Long bookingId;

    private String pickupLocation;

    private String dropLocation;

    private String driverName;

    private double driverRating;

    private String licenseNumber;

    private String vehicleDescription;

    // Constructor mặc định
    public BookingResponse() {
    }

    // Constructor đầy đủ tham số
    public BookingResponse(Long bookingId, String pickupLocation, String dropLocation,
                           String driverName, double driverRating,
                           String licenseNumber, String vehicleDescription) {
        this.bookingId = bookingId;
        this.pickupLocation = pickupLocation;
        this.dropLocation = dropLocation;
        this.driverName = driverName;
        this.driverRating = driverRating;
        this.licenseNumber = licenseNumber;
        this.vehicleDescription = vehicleDescription;
    }

    // Getter và Setter
    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public String getPickupLocation() {
        return pickupLocation;
    }

    public void setPickupLocation(String pickupLocation) {
        this.pickupLocation = pickupLocation;
    }

    public String getDropLocation() {
        return dropLocation;
    }

    public void setDropLocation(String dropLocation) {
        this.dropLocation = dropLocation;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public double getDriverRating() {
        return driverRating;
    }

    public void setDriverRating(double driverRating) {
        this.driverRating = driverRating;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getVehicleDescription() {
        return vehicleDescription;
    }

    public void setVehicleDescription(String vehicleDescription) {
        this.vehicleDescription = vehicleDescription;
    }
}
