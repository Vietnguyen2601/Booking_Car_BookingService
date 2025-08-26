package com.example.booking.entities;

import com.example.booking.enums.VehicleBookingStatus;
import com.example.booking.enums.VehicleStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity(name = "vehicle")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "vehicle_type_id", nullable = false) // FK
    private VehicleType vehicleType;

    private String license_plate;

    private LocalDateTime created_at;

    private VehicleStatus status;

    private VehicleBookingStatus bookingStatus;

    @OneToMany(mappedBy = "vehicle", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Assign> assigns = new HashSet<>();

}
