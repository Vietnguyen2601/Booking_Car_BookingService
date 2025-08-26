package com.example.booking.services.Impls;

import com.example.booking.dtos.response.DispatchResponse;
import com.example.booking.enums.BookingStatus;
import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.response.BookingResponse;
import com.example.booking.entities.Booking;
import com.example.booking.repositories.BookingRepository;
import com.example.booking.services.BookingService;
import com.example.booking.services.DispatchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Random;

@Service
@RequiredArgsConstructor
@Slf4j
public class BookingServiceImpls implements BookingService {

    private final BookingRepository bookingRepository;

    private final DispatchService dispatchService;

    @Override
    public BookingResponse createBooking(Long id, BookingRequest bookingRequest) {
        log.info("BookingServiceImpls.createBooking()");

        log.info("BookingServiceImpls.createBooking() for customerId: {}", id);

        DispatchResponse dispatch = dispatchService.getDispatchForBooking(bookingRequest.getVehicleType());

        // Generate paymentId based on PaymentMethod (mock logic)
        Long paymentId = new Random().nextLong(1, 1000); // Mock paymentId

        // Create Booking entity
        Booking booking = Booking.builder()
                .driverId(dispatch.getDriverId())
                .vehicleId(dispatch.getVehicleId())
                .pickupLocation(bookingRequest.getPickupLocation())
                .dropOffLocation(bookingRequest.getDropOffLocation())
                .bookingTime(LocalDateTime.now().toString())
                .status(BookingStatus.PENDING)
                .paymentId(paymentId)
                .createdAt(LocalDateTime.now())
                .cancellationId(null)
                .build();

        // Save booking to database
        Booking savedBooking = bookingRepository.save(booking);

        // Map to BookingResponse
        BookingResponse response = new BookingResponse();
        response.setBookingId(savedBooking.getBookingId());
        response.setPickupLocation(savedBooking.getPickupLocation());
        response.setDropLocation(savedBooking.getDropOffLocation());

        return response;

    }
}
