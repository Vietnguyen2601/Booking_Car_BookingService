package com.example.booking.repositories;

import com.example.booking.entities.Assign;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignRepository extends JpaRepository<Assign, Long> {
    List<Assign> findByVehicleId(Long vehicleId);

}
