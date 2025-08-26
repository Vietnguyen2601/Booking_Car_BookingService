package com.example.booking.repositories;

import com.example.booking.entities.Vehicle;
import com.example.booking.entities.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface VehicleTypeRepository extends JpaRepository<VehicleType, Long> {
    VehicleType findByName(String name);
}
