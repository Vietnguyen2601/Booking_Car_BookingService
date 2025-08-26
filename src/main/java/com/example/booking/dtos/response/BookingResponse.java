package com.example.booking.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingResponse {

    private Long bookingId;

    private String pickupLocation;

    private String dropLocation;

    private String driverName;

    private String driverRating;

    private String licenseNumber;

    private String vehicleDescription;
}
