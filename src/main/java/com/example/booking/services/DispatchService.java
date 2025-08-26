package com.example.booking.services;

import com.example.booking.dtos.response.DispatchResponse;

public interface DispatchService {

    DispatchResponse getDispatchForBooking(String vehicleType);

}
