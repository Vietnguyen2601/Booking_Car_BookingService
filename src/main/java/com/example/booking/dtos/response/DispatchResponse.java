package com.example.booking.dtos.response;

import com.example.booking.dtos.response.valueobject.DriverDTO;
import com.example.booking.dtos.response.valueobject.VehicleDTO;
import com.example.booking.enums.DispatchStatus;

public class DispatchResponse {
    private Long dispatchId;

    private Double latitude;     // tọa độ điểm xuất phát (vĩ độ)

    private Double longitude;

    private DispatchStatus status;

    private DriverDTO driver;

    private VehicleDTO vehicle;

    private String message;

    public DispatchResponse() {
    }

    public DispatchResponse(Long dispatchId, Double latitude, Double longitude, DispatchStatus status, DriverDTO driver, VehicleDTO vehicle, String message) {
        this.dispatchId = dispatchId;
        this.latitude = latitude;
        this.longitude = longitude;
        this.status = status;
        this.driver = driver;
        this.vehicle = vehicle;
        this.message = message;
    }

    public Long getDispatchId() {
        return dispatchId;
    }

    public void setDispatchId(Long dispatchId) {
        this.dispatchId = dispatchId;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public DispatchStatus getStatus() {
        return status;
    }

    public void setStatus(DispatchStatus status) {
        this.status = status;
    }

    public DriverDTO getDriver() {
        return driver;
    }

    public void setDriver(DriverDTO driver) {
        this.driver = driver;
    }

    public VehicleDTO getVehicle() {
        return vehicle;
    }

    public void setVehicle(VehicleDTO vehicle) {
        this.vehicle = vehicle;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
