package com.example.booking.services;

import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.requests.BookingTimeRequest;
import com.example.booking.dtos.requests.CancelBookingRequest;
import com.example.booking.dtos.response.BookingResponse;
import com.example.booking.entities.Booking;
import com.example.booking.enums.BookingStatus;
import org.hibernate.query.Page;

import java.awt.print.Pageable;
import java.util.List;

public interface BookingService {

    BookingResponse createBooking(BookingRequest bookingRequest);

    List<Booking> getAllBookings();

    String cancelBooking(CancelBookingRequest cancelBookingRequest);

    Booking createScheduledBooking(BookingTimeRequest request);

    void handleScheduledBookingReminder(Long bookingId);
}
