package com.example.booking.entities;

import com.example.booking.enums.BookingStatus;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.time.LocalDateTime;

@Entity(name = "booking")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long bookingId;

    private Long customerId;

    private Long driverId;

    private Long vehicleId;

    private String pickupLocation;

    private String dropOffLocation;

    private String bookingTime;

    private BookingStatus status;

    private Long paymentId;

    private LocalDateTime createdAt;

    private Long cancellationId;
}