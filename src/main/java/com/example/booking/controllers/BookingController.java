package com.example.booking.controllers;

import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.requests.BookingTimeRequest;
import com.example.booking.dtos.requests.CancelBookingRequest;
import com.example.booking.dtos.response.BookingResponse;
import com.example.booking.entities.Booking;
import com.example.booking.enums.BookingStatus;
import com.example.booking.services.BookingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/bookings")
@Slf4j
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping("/create")
    public ResponseEntity<BookingResponse> createBooking(@Valid @RequestBody BookingRequest bookingRequest) {
//        log.info("Creating booking for customer");
        return ResponseEntity.ok(bookingService.createBooking(bookingRequest));
    }

//    TODO paging get all
    @GetMapping("/getAllBookings")
    public ResponseEntity<List<Booking>> getAllBookings() {
//        log.info("Fetching all bookings");
        return ResponseEntity.ok(bookingService.getAllBookings()); // Placeholder for actual implementation
    }

    @PostMapping("/cancelBooking")
    public ResponseEntity<String> cancelBooking(@RequestBody CancelBookingRequest cancelBookingRequest) {
        return ResponseEntity.ok(bookingService.cancelBooking(cancelBookingRequest));
    }

    //Hold xe
    @PostMapping("/schedule")
    public ResponseEntity<Booking> createScheduledBooking(@RequestBody BookingTimeRequest request) {
        Booking booking = bookingService.createScheduledBooking(request);
        return ResponseEntity.ok(booking);
    }
}
