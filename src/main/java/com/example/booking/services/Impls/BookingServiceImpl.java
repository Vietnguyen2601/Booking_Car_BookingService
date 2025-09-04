package com.example.booking.services.Impls;

import com.example.booking.dtos.response.DispatchResponse;
import com.example.booking.enums.BookingStatus;
import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.response.BookingResponse;
import com.example.booking.entities.Booking;
import com.example.booking.intergrations.DispatchClient;
import com.example.booking.repositories.BookingRepository;
import com.example.booking.services.BookingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.Objects;
import java.util.Random;

@Service
@Slf4j
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    private final DispatchClient dispatchClient;


    public BookingServiceImpl(BookingRepository bookingRepository, DispatchClient dispatchClient) {
        this.bookingRepository = bookingRepository;
        this.dispatchClient = dispatchClient;
    }

    @Override
    public BookingResponse createBooking(BookingRequest bookingRequest) {
//        log.info("BookingServiceImpls.createBooking()");
//
//        log.info("BookingServiceImpls.createBooking() for customerId: {}", id);

        ResponseEntity<DispatchResponse> dispatchResponse = dispatchClient.dispatch();

        DispatchResponse dispatch = Objects.requireNonNull(dispatchResponse.getBody()) ;
//      TODO: dispatchResponse cảu dispatchService sẽ có cục trong dispatchBody, đảm bảo response.getBody() không null

        Long customerId = bookingRequest.getUserId();
        // Generate paymentId based on PaymentMethod (mock logic)
        Long paymentId = new Random().nextLong(1, 10); // Mock paymentId

        Long driverId = dispatch.getDriverId();
        Long vehicleId = dispatch.getVehicleId();
        String licenseNumber = dispatch.getLicenseNumber();
        String driverName = dispatch.getDriverName();
        double driverRating = dispatch.getDriverRating();
        String vehicleDescription = dispatch.getVehicleDescription();

        // Create Booking entity
        Booking booking = new Booking(
                null,
                customerId,
                driverId,
                vehicleId,
                bookingRequest.getPickupLocation(),
                bookingRequest.getDropOffLocation(),
                LocalDateTime.now().toString(),
                BookingStatus.PENDING,
                paymentId,
                LocalDateTime.now(),
                null
        );

        // Save booking to database
        Booking savedBooking = bookingRepository.save(booking);

        // Map to BookingResponse
        BookingResponse response = new BookingResponse();
        response.setBookingId(savedBooking.getBookingId());
        response.setPickupLocation(savedBooking.getPickupLocation());
        response.setDropLocation(savedBooking.getDropOffLocation());
        response.setLicenseNumber(licenseNumber); // Mock license number
        response.setDriverName(driverName); // Mock driver name
        response.setDriverRating(driverRating);
        response.setVehicleDescription(vehicleDescription);

        return response;

    }
}
