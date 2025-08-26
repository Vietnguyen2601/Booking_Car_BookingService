package com.example.booking.services;

import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.response.BookingResponse;

public interface BookingService {

    BookingResponse createBooking(Long id ,BookingRequest bookingRequest);
}
