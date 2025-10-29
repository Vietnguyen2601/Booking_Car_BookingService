package com.example.booking.services.impls;

import com.example.booking.dtos.requests.BookingRequest;
import com.example.booking.dtos.requests.DispatchRequest;
import com.example.booking.dtos.response.BookingResponse;
import com.example.booking.dtos.response.DispatchResponse;
import com.example.booking.dtos.response.valueobject.DriverDTO;
import com.example.booking.dtos.response.valueobject.VehicleDTO;
import com.example.booking.entities.Booking;
import com.example.booking.enums.BookingStatus;
import com.example.booking.enums.ErrorCode;
import com.example.booking.exceptions.BookingServiceException;
import com.example.booking.exceptions.DispatchIntegrationException;
import com.example.booking.intergrations.DispatchClient;
import com.example.booking.repositories.BookingRepository;
import com.example.booking.repositories.CancelLogRepository;
import com.example.booking.services.RedisService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.concurrent.SimpleAsyncTaskScheduler;

import java.time.LocalDateTime;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class BookingServiceImplTest {

    @InjectMocks
    BookingServiceImpl bookingService;

    @Mock
    BookingRepository bookingRepository;

    @Mock
    DispatchClient dispatchClient;

    @Mock
    CancelLogRepository cancelLogRepository;

    @Mock
    RedisService redisService;

    @Mock
    SimpleAsyncTaskScheduler taskScheduler;

    @Test
    void testCreateBooking_Success() {
        // Arrange
        BookingRequest bookingRequest = new BookingRequest();
        bookingRequest.setUserId("customer123");
        bookingRequest.setVehicleType(1L);
        bookingRequest.setStartLatitude(10.0);
        bookingRequest.setStartLongitude(20.0);
        bookingRequest.setEndLatitude(30.0);
        bookingRequest.setEndLongitude(40.0);
        bookingRequest.setPickupLocation("123 Pickup St");
        bookingRequest.setDropOffLocation("456 Dropoff St");

        DispatchResponse dispatchResponse = new DispatchResponse();
        VehicleDTO vehicle = new VehicleDTO();
        vehicle.setVehicleId(1L);
        vehicle.setLicensePlate("ABC123");
        vehicle.setVehicleName("Toyota Camry");
        DriverDTO driver = new DriverDTO();
        driver.setDriverId(2L);
        driver.setName("John Doe");
        dispatchResponse.setVehicle(vehicle);
        dispatchResponse.setDriver(driver);

        ResponseEntity<DispatchResponse> responseEntity = new ResponseEntity<>(dispatchResponse, HttpStatus.OK);

        Booking savedBooking = new Booking(
                1L,
                "customer123",
                2L,
                1L,
                10.0,
                20.0,
                30.0,
                40.0,
                "123 Pickup St",
                "456 Dropoff St",
                LocalDateTime.now().toString(),
                BookingStatus.PENDING,
                new Random().nextLong(1, 10),
                LocalDateTime.now(),
                null,
                null
        );

        when(dispatchClient.dispatch(any(DispatchRequest.class))).thenReturn(responseEntity);
        when(bookingRepository.save(any(Booking.class))).thenReturn(savedBooking);

        // Act
        BookingResponse response = bookingService.createBooking(bookingRequest);

        // Assert
        assertNotNull(response);
        assertEquals(savedBooking.getBookingId(), response.getBookingId());
        assertEquals("123 Pickup St", response.getPickupLocation());
        assertEquals("456 Dropoff St", response.getDropLocation());
        assertEquals("ABC123", response.getLicenseNumber());
        assertEquals("John Doe", response.getDriverName());
        assertEquals("Toyota Camry", response.getVehicleDescription());

        verify(dispatchClient, times(1)).dispatch(any(DispatchRequest.class));
        verify(bookingRepository, times(1)).save(any(Booking.class));
    }

    @Test
    void testCreateBooking_DispatchClientFailure_ThrowsDispatchIntegrationException() {
        // Arrange
        BookingRequest bookingRequest = new BookingRequest();
        bookingRequest.setUserId("customer123");
        bookingRequest.setVehicleType(1L);
        bookingRequest.setStartLatitude(10.0);
        bookingRequest.setStartLongitude(20.0);
        bookingRequest.setEndLatitude(30.0);
        bookingRequest.setEndLongitude(40.0);
        bookingRequest.setPickupLocation("123 Pickup St");
        bookingRequest.setDropOffLocation("456 Dropoff St");

        when(dispatchClient.dispatch(any(DispatchRequest.class))).thenThrow(new RuntimeException("Dispatch service unavailable"));

        // Act & Assert
        DispatchIntegrationException exception = assertThrows(DispatchIntegrationException.class, () -> {
            bookingService.createBooking(bookingRequest);
        });

        assertEquals(ErrorCode.CONNECT_DISPATCH_FAILD, exception.getErrorCode());
        assertEquals(HttpStatus.SERVICE_UNAVAILABLE, exception.getStatus());

        verify(dispatchClient, times(1)).dispatch(any(DispatchRequest.class));
        verify(bookingRepository, never()).save(any(Booking.class));
    }

    @Test
    void testCreateBooking_NullDispatchResponse_ThrowsDispatchIntegrationException() {
        // Arrange
        BookingRequest bookingRequest = new BookingRequest();
        bookingRequest.setUserId("customer123");
        bookingRequest.setVehicleType(1L);
        bookingRequest.setStartLatitude(10.0);
        bookingRequest.setStartLongitude(20.0);
        bookingRequest.setEndLatitude(30.0);
        bookingRequest.setEndLongitude(40.0);
        bookingRequest.setPickupLocation("123 Pickup St");
        bookingRequest.setDropOffLocation("456 Dropoff St");

        when(dispatchClient.dispatch(any(DispatchRequest.class))).thenReturn(null);

        // Act & Assert
        DispatchIntegrationException exception = assertThrows(DispatchIntegrationException.class, () -> {
            bookingService.createBooking(bookingRequest);
        });

        assertEquals(ErrorCode.INVALID_DISPATH_RESPONSE, exception.getErrorCode());
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getStatus());

        verify(dispatchClient, times(1)).dispatch(any(DispatchRequest.class));
        verify(bookingRepository, never()).save(any(Booking.class));
    }

    @Test
    void testCreateBooking_DatabaseSaveFailure_ThrowsBookingServiceException() {
        // Arrange
        BookingRequest bookingRequest = new BookingRequest();
        bookingRequest.setUserId("customer123");
        bookingRequest.setVehicleType(1L);
        bookingRequest.setStartLatitude(10.0);
        bookingRequest.setStartLongitude(20.0);
        bookingRequest.setEndLatitude(30.0);
        bookingRequest.setEndLongitude(40.0);
        bookingRequest.setPickupLocation("123 Pickup St");
        bookingRequest.setDropOffLocation("456 Dropoff St");

        DispatchResponse dispatchResponse = new DispatchResponse();
        VehicleDTO vehicle = new VehicleDTO();
        vehicle.setVehicleId(1L);
        vehicle.setLicensePlate("ABC123");
        vehicle.setVehicleName("Toyota Camry");
        DriverDTO driver = new DriverDTO();
        driver.setDriverId(2L);
        driver.setName("John Doe");
        dispatchResponse.setVehicle(vehicle);
        dispatchResponse.setDriver(driver);

        ResponseEntity<DispatchResponse> responseEntity = new ResponseEntity<>(dispatchResponse, HttpStatus.OK);

        when(dispatchClient.dispatch(any(DispatchRequest.class))).thenReturn(responseEntity);
        when(bookingRepository.save(any(Booking.class))).thenThrow(new RuntimeException("Database error"));

        // Act & Assert
        BookingServiceException exception = assertThrows(BookingServiceException.class, () -> {
            bookingService.createBooking(bookingRequest);
        });

        assertEquals(ErrorCode.BOOKING_FAILD, exception.getErrorCode());
        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, exception.getStatus());

        verify(dispatchClient, times(1)).dispatch(any(DispatchRequest.class));
        verify(bookingRepository, times(1)).save(any(Booking.class));
    }
}