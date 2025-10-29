package com.example.booking.repositories;

import com.example.booking.entities.Booking;
import com.example.booking.entities.CancelLog;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CancelLogRepository extends JpaRepository<CancelLog, Long> {
}
