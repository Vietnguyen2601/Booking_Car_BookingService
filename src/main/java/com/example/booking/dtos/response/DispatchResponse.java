package com.example.booking.dtos.response;

public class DispatchResponse {

    private Long vehicleId;

    private Long driverId;

    private String driverName;

    private float driverRating;

    private String licenseNumber;

    private String vehicleDescription;

    // Constructor rỗng
    public DispatchResponse() {
    }

    // Constructor đầy đủ
    public DispatchResponse(Long vehicleId, Long driverId, String driverName, float driverRating,
                            String licenseNumber, String vehicleDescription) {
        this.vehicleId = vehicleId;
        this.driverId = driverId;
        this.driverName = driverName;
        this.driverRating = driverRating;
        this.licenseNumber = licenseNumber;
        this.vehicleDescription = vehicleDescription;
    }

    // Getter và Setter
    public Long getVehicleId() {
        return vehicleId;
    }

    public void setVehicleId(Long vehicleId) {
        this.vehicleId = vehicleId;
    }

    public Long getDriverId() {
        return driverId;
    }

    public void setDriverId(Long driverId) {
        this.driverId = driverId;
    }

    public String getDriverName() {
        return driverName;
    }

    public void setDriverName(String driverName) {
        this.driverName = driverName;
    }

    public float getDriverRating() {
        return driverRating;
    }

    public void setDriverRating(float driverRating) {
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
