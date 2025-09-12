package com.example.booking.services.Impls;

import com.example.booking.dtos.requests.DispatchRequest;
import com.example.booking.dtos.response.DispatchResponse;
import com.example.booking.enums.BookingStatus;
import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.response.BookingResponse;
import com.example.booking.entities.Booking;
import com.example.booking.intergrations.DispatchClient;
import com.example.booking.repositories.BookingRepository;
import com.example.booking.services.BookingService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Random;

@Service
@Slf4j
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;

    private final DispatchClient dispatchClient;

    @PersistenceContext
    private EntityManager entityManager;

    public BookingServiceImpl(BookingRepository bookingRepository, DispatchClient dispatchClient) {
        this.bookingRepository = bookingRepository;
        this.dispatchClient = dispatchClient;
    }

    @Override
    public BookingResponse createBooking(BookingRequest bookingRequest) {
//        // Lấy giá trị tiếp theo từ sequence
//        Long sequenceValue = getNextSequenceValue();
//        // Format thành Bxxx
//        String bookingId = Booking.formatBookingId(sequenceValue);

        String customerId = bookingRequest.getUserId();
        // Generate paymentId based on PaymentMethod (mock logic)
        Long paymentId = new Random().nextLong(1, 10); // Mock paymentId

        // Create Booking entity
        Booking booking = new Booking(
                null,
                customerId,
                null,
                null,
                bookingRequest.getStartLatitude(),
                bookingRequest.getStartLongitude(),
                bookingRequest.getEndLatitude(),
                bookingRequest.getEndLongitude(),
                bookingRequest.getPickupLocation(),
                bookingRequest.getDropOffLocation(),
                LocalDateTime.now().toString(),
                BookingStatus.PENDING,
                paymentId,
                LocalDateTime.now(),
                null
        );


        DispatchRequest dispatchRequest = new DispatchRequest(
                booking.getBookingId(),
                bookingRequest.getVehicleType(),
                bookingRequest.getStartLatitude(),
                bookingRequest.getStartLongitude(),
                bookingRequest.getEndLatitude(),
                bookingRequest.getEndLongitude()
        );

        ResponseEntity<DispatchResponse> dispatchResponse = dispatchClient.dispatch(dispatchRequest);

        DispatchResponse dispatch = Objects.requireNonNull(dispatchResponse.getBody()) ;
//      TODO: dispatchResponse cảu dispatchService sẽ có cục trong dispatchBody, đảm bảo response.getBody() không null

        //Get information from dispatch response for booking response
        String licenseNumber = dispatch.getVehicle().getLicensePlate();
        String driverName = dispatch.getDriver().getName();
        String vehicleDescription = dispatch.getVehicle().getVehicleName();

        // Update booking with driver and vehicle info
        booking.setDriverId(dispatch.getDriver().getDriverId());
        booking.setVehicleId(dispatch.getVehicle().getVehicleId());

        // Save booking to database
        Booking savedBooking = bookingRepository.save(booking);

        // Map to BookingResponse
        BookingResponse response = new BookingResponse();
        response.setBookingId(savedBooking.getBookingId());
        response.setPickupLocation(savedBooking.getPickupLocation());
        response.setDropLocation(savedBooking.getDropOffLocation());
        response.setLicenseNumber(licenseNumber);
        response.setDriverName(driverName);
        response.setVehicleDescription(vehicleDescription);

        return response;
    }

    @Override
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Override
    public String cancelBooking(String bookingId) {
        Booking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking != null) {
            booking.setStatus(BookingStatus.CANCELLED);
            bookingRepository.save(booking);
            return "Booking with ID " + bookingId + " has been cancelled.";
        }
        return "Booking with ID " + bookingId + " not found.";
    }

    private Long getNextSequenceValue() {
        return ((Number) entityManager
                .createNativeQuery("SELECT nextval('booking_sequence')")
                .getSingleResult()).longValue();
    }
}
