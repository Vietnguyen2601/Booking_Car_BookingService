package com.example.booking.services.Impls;

import com.example.booking.dtos.response.DispatchResponse;
import com.example.booking.entities.Assign;
import com.example.booking.entities.Driver;
import com.example.booking.entities.Vehicle;
import com.example.booking.entities.VehicleType;
import com.example.booking.repositories.AssignRepository;
import com.example.booking.repositories.DriverRepository;
import com.example.booking.repositories.VehicleRepository;
import com.example.booking.repositories.VehicleTypeRepository;
import com.example.booking.services.DispatchService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;


@Service
@RequiredArgsConstructor
@Slf4j
public class DispatchServiceImpls implements DispatchService {

    private final VehicleTypeRepository vehicleTypeRepository;

    private final VehicleRepository vehicleRepository;

    private final DriverRepository driverRepository;

    private final Random random = new Random();

    private final AssignRepository assignRepository;

    @Override
    public DispatchResponse getDispatchForBooking(String vehicleTypeName){
        // Lấy VehicleType
        VehicleType vehicleType = vehicleTypeRepository.findByName(vehicleTypeName);

        // Lấy danh sách Vehicle thuộc loại này
        List<Vehicle> vehicles = vehicleRepository.findByVehicleTypeId(vehicleType.getId());


        // Random 1 vehicle
        Vehicle vehicle = vehicles.get(random.nextInt(vehicles.size()));

        // Lấy danh sách Assign (để tìm driver hợp lệ)
        List<Assign> assigns = assignRepository.findByVehicleId(vehicle.getId());
        if (assigns.isEmpty()) {
            throw new RuntimeException("No driver assigned to vehicle: " + vehicle.getId());
        }

        // Random 1 driver
        Assign assign = assigns.get(random.nextInt(assigns.size()));
        Driver driver = assign.getDriver();

        // Map sang DispatchResponse
        DispatchResponse response = new DispatchResponse();
        response.setVehicleId(vehicle.getId());
        response.setLicenseNumber(vehicle.getLicense_plate());
        response.setVehicleDescription(vehicleType.getDescription());

        if (driver != null) {
            response.setDriverId(driver.getId());
            response.setDriverName(driver.getName());
            response.setDriverRating(driver.getRating());
        }

        return response;
    }
}
