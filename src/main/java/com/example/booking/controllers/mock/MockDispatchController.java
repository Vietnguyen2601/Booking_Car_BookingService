package com.example.booking.controllers.mock;

import com.example.booking.dtos.response.DispatchResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class MockDispatchController {

//    @GetMapping(value = "${openfeign.dispatchClient.url.get-all-dispatch}")
//    public ResponseEntity<DispatchResponse> dispatches() {
//        DispatchResponse dispatchResponse = new DispatchResponse();
//        dispatchResponse.setDriverId(1L);
//        dispatchResponse.setDriverName("John Doe");
//        dispatchResponse.setDriverRating(4.5f);
//        dispatchResponse.setLicenseNumber("ABC123");
//        dispatchResponse.setVehicleDescription("Toyota Camry");
//        dispatchResponse.setVehicleId(1L);
//        return ResponseEntity.ok(dispatchResponse);
//    }
}
