package com.example.booking.services.impls;

import com.example.booking.dtos.requests.BookingTimeRequest;
import com.example.booking.dtos.requests.CancelBookingRequest;
import com.example.booking.dtos.requests.DispatchRequest;
import com.example.booking.dtos.response.DispatchResponse;
import com.example.booking.entities.CancelLog;
import com.example.booking.enums.BookingStatus;
import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.response.BookingResponse;
import com.example.booking.entities.Booking;
import com.example.booking.enums.ErrorCode;
import com.example.booking.exceptions.DispatchIntegrationException;
import com.example.booking.exceptions.BookingServiceException;
import com.example.booking.intergrations.DispatchClient;
import com.example.booking.repositories.BookingRepository;
import com.example.booking.repositories.CancelLogRepository;
import com.example.booking.services.BookingService;
import com.example.booking.services.RedisService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.concurrent.SimpleAsyncTaskScheduler;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;

import java.time.Duration;
import java.time.Instant;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Random;

@Service
@Slf4j
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final DispatchClient dispatchClient;
    private final CancelLogRepository cancelLogRepository;
    private final RedisService redisService ;
    private final SimpleAsyncTaskScheduler taskScheduler;

    @Autowired
    public BookingServiceImpl(BookingRepository bookingRepository, DispatchClient dispatchClient,
                              CancelLogRepository cancelLogRepository, RedisService redisService,
                              SimpleAsyncTaskScheduler taskScheduler) {
        this.bookingRepository = bookingRepository;
        this.dispatchClient = dispatchClient;
        this.cancelLogRepository = cancelLogRepository;
        this.redisService = redisService;
        this.taskScheduler = taskScheduler;
    }


    @Override
    public BookingResponse createBooking(BookingRequest bookingRequest) {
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
                null,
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

        ResponseEntity<DispatchResponse> dispatchResponse;
        try {
            dispatchResponse = dispatchClient.dispatch(dispatchRequest);
        } catch (Exception e) {
            throw new DispatchIntegrationException(ErrorCode.CONNECT_DISPATCH_FAILD, HttpStatus.SERVICE_UNAVAILABLE);
        }

        if (dispatchResponse == null || dispatchResponse.getBody() == null) {
            throw new DispatchIntegrationException(ErrorCode.INVALID_DISPATH_RESPONSE, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        DispatchResponse dispatch = Objects.requireNonNull(dispatchResponse.getBody()) ;
//      TODO: dispatchResponse cảu dispatchService sẽ có cục trong dispatchBody, đảm bảo response.getBody() không null

        //Get information from dispatch response for booking response
        String licenseNumber = dispatch.getVehicle().getLicensePlate();
        String driverName = dispatch.getDriver().getName();
        String vehicleDescription = dispatch.getVehicle().getVehicleName();

        // Update booking with driver and vehicle info
        booking.setDriverId(dispatch.getDriver().getDriverId());
        booking.setVehicleId(dispatch.getVehicle().getVehicleId());

        // Save booking to database and check for failure
        Booking savedBooking;
        try {
            savedBooking = bookingRepository.save(booking);
            if (savedBooking == null) {
                throw new BookingServiceException(ErrorCode.BOOKING_FAILD, HttpStatus.INTERNAL_SERVER_ERROR);
            }
        } catch (Exception e) {
//            log.error("Failed to save booking: {}", e.getMessage());
            throw new BookingServiceException(ErrorCode.BOOKING_FAILD, HttpStatus.INTERNAL_SERVER_ERROR);
        }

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
    public String cancelBooking(CancelBookingRequest cancelBookingRequest) {
        Long bookingId = cancelBookingRequest.getBookingId();
        String reason = cancelBookingRequest.getReason();

        CancelLog cancelLog = new CancelLog();
        cancelLog.setBookingId(bookingId);
        cancelLog.setReason(reason);
        cancelLog.setCancelDate(LocalDateTime.now());

        cancelLogRepository.save(cancelLog);


        Booking booking = bookingRepository.findById(bookingId).orElse(null);
        if (booking != null) {
            booking.setStatus(BookingStatus.CANCELLED);
            bookingRepository.save(booking);
            return "Booking with ID " + bookingId + " has been cancelled.";
        }


        return "Booking with ID " + cancelBookingRequest.getBookingId() + " not found.";
    }

    @Override
    public Booking createScheduledBooking(BookingTimeRequest bookingRequest) {

        //Tạo 1 booking có status là scheduledTime
        String customerId = bookingRequest.getCustomerId();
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
                BookingStatus.SCHEDULED,
                paymentId,
                LocalDateTime.now(),
                null,
                bookingRequest.getScheduledTime()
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
        try {
            dispatchResponse = dispatchClient.dispatch(dispatchRequest);
        } catch (Exception e) {
//            log.error("Dispatch client error: {}", e.getMessage());
            throw new DispatchIntegrationException(ErrorCode.CONNECT_DISPATCH_FAILD, HttpStatus.SERVICE_UNAVAILABLE);
        }

        if (dispatchResponse == null || dispatchResponse.getBody() == null) {
            throw new DispatchIntegrationException(ErrorCode.INVALID_DISPATH_RESPONSE, HttpStatus.INTERNAL_SERVER_ERROR);
        }

        DispatchResponse dispatch = Objects.requireNonNull(dispatchResponse.getBody()) ;

        // Update booking with driver and vehicle info
        booking.setDriverId(dispatch.getDriver().getDriverId());
        booking.setVehicleId(dispatch.getVehicle().getVehicleId());

        bookingRepository.save(booking);

        // Đặt TTL Redis = full time to scheduled
        LocalDateTime now = LocalDateTime.now();
        Duration fullDuration = Duration.between(now, bookingRequest.getScheduledTime());
        long ttlSeconds = fullDuration.getSeconds();
        redisService.cacheScheduledBooking(booking, ttlSeconds);

        // Mới: Tính delay cho reminder (3/4 full time)
        Duration reminderDelay = fullDuration.multipliedBy(3).dividedBy(4);
        Instant reminderInstant = now.plus(reminderDelay).atZone(java.time.ZoneId.systemDefault()).toInstant();

        // Schedule reminder
        taskScheduler.schedule(() -> handleScheduledBookingReminder(booking.getBookingId()), reminderInstant);

        return booking;
    }

    @Override
    public void handleScheduledBookingReminder(Long bookingId) {
        // Mới: Lấy từ Redis trước (nhanh)
        Booking booking = redisService.getScheduledBooking(bookingId);
        if (booking == null) {
            // Fallback DB
            booking = bookingRepository.findById(bookingId).orElse(null);
        }
        if (booking == null || booking.getStatus() == BookingStatus.CANCELLED || booking.getStatus() != BookingStatus.SCHEDULED) {
            return;
        }

        // TODO: Gọi NotificationService gửi cho customer và driver
        // Ví dụ: notificationService.sendReminder(booking.getCustomerId(), booking.getDriverId(), "Reminder: Booking " + bookingId + " sắp bắt đầu!");
        System.out.println("Sending reminder for booking " + bookingId + " to customer " + booking.getCustomerId() + " and driver " + booking.getDriverId());
    }

}
