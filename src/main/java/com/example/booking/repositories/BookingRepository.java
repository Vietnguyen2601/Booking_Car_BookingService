package com.example.booking.repositories;

import com.example.booking.entities.Booking;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookingRepository extends JpaRepository<Booking, Long> {
//    @Override
//    Page<Booking> findAll(Pageable pageable);
}
