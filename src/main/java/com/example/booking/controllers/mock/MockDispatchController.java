package com.example.booking.controllers.mock;

import com.example.booking.dtos.requests.DispatchRequest;
import com.example.booking.dtos.response.DispatchResponse;
import com.example.booking.dtos.response.valueobject.DriverDTO;
import com.example.booking.dtos.response.valueobject.VehicleDTO;
import com.example.booking.enums.DispatchStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@Controller
public class MockDispatchController {

    @PostMapping("/v1/dispatch/job")
    public ResponseEntity<DispatchResponse> dispatches(@RequestBody(required = false) DispatchRequest dispatchRequest ) {
        // Tạo DriverDTO
        DriverDTO driver = new DriverDTO();
        driver.setDriverId(1L);
        driver.setName("John Doe");

        // Tạo VehicleDTO
        VehicleDTO vehicle = new VehicleDTO();
        vehicle.setVehicleId(1L);
        vehicle.setVehicleName("Toyota Camry");
        vehicle.setLicensePlate("ABC123");
        vehicle.setStatus("AVAILABLE"); // Giá trị mặc định hợp lý
        vehicle.setDriver(driver); // Liên kết driver với vehicle
        vehicle.setLatitude(10.7769); // Tọa độ TP.HCM (vĩ độ)
        vehicle.setLongitude(106.7009); // Tọa độ TP.HCM (kinh độ)
        vehicle.setVehicleType(1L); // Giả định ID loại xe (4 chỗ)

        // Tạo DispatchResponse
        DispatchResponse dispatchResponse = new DispatchResponse();
        dispatchResponse.setDispatchId(1L); // Giá trị giả định
        dispatchResponse.setLatitude(10.7769); // Tọa độ giống vehicle
        dispatchResponse.setLongitude(106.7009); // Tọa độ giống vehicle
        dispatchResponse.setStatus(DispatchStatus.PENDING); // Giả định trạng thái
        dispatchResponse.setDriver(driver);
        dispatchResponse.setVehicle(vehicle);
        dispatchResponse.setMessage("Dispatch assigned successfully");

        return ResponseEntity.ok(dispatchResponse);
    }

}
