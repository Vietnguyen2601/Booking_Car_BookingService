package com.example.booking.dtos.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DispatchResponse {

    private Long vehicleId;

    private Long driverId;

    private String driverName;

    private float driverRating;

    private String licenseNumber;

    private String vehicleDescription;

}
