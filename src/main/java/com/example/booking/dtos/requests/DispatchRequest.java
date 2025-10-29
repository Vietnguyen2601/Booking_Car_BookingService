package com.example.booking.dtos.requests;

    public class DispatchRequest {
        private Long bookingId;
        private Long vehicleType;
        private Double startLatitude;     // tọa độ điểm xuất phát (vĩ độ)
        private Double startLongitude;
        private Double endLatitude;     // tọa độ điểm kết thúc (vĩ độ)
        private Double endLongitude;

    public DispatchRequest() {
    }

    public DispatchRequest(Long bookingId, Long vehicleType, Double startLatitude, Double startLongitude, Double endLatitude, Double endLongitude) {
        this.bookingId = bookingId;
        this.vehicleType = vehicleType;
        this.startLatitude = startLatitude;
        this.startLongitude = startLongitude;
        this.endLatitude = endLatitude;
        this.endLongitude = endLongitude;
    }

    public Long getBookingId() {
        return bookingId;
    }

    public void setBookingId(Long bookingId) {
        this.bookingId = bookingId;
    }

    public Long getVehicleType() {
        return vehicleType;
    }

    public void setVehicleType(Long vehicleType) {
        this.vehicleType = vehicleType;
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
}
