package com.example.booking.dtos.response.valueobject;

public class DriverDTO {
    private long driverId;
    private String name;

    public DriverDTO() {
    }
    public DriverDTO(long driverId, String name) {
        this.driverId = driverId;
        this.name = name;
    }

    public long getDriverId() {
        return driverId;
    }

    public void setDriverId(long driverId) {
        this.driverId = driverId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
