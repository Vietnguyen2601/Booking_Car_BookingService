package com.example.booking.dtos.requests;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookingRequest {

    private Long customerId;

    private String pickupLocation;

    private String dropOffLocation;

    private String vehicleType;

    private String paymentMethod;

}
