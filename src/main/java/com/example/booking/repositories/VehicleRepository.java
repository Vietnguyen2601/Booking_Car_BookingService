package com.example.booking.repositories;

import com.example.booking.entities.Vehicle;
import com.example.booking.entities.VehicleType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByVehicleTypeId(Long vehicleTypeId);
}
