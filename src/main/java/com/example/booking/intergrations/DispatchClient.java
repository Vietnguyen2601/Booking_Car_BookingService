package com.example.booking.intergrations;

import com.example.booking.dtos.response.DispatchResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(  name = "${openfeign.dispatchClient.name}",
        url = "${spring.cloud.dispatchClient.client.config.dispatchClient.url}")
public interface DispatchClient {
        @GetMapping(
                value = "${openfeign.dispatchClient.url.get-all-dispatch}",
                consumes = "application/json")
        ResponseEntity<DispatchResponse> dispatch();
}
