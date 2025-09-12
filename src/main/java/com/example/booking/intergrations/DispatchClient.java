package com.example.booking.intergrations;

import com.example.booking.dtos.requests.DispatchRequest;
import com.example.booking.dtos.response.DispatchResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(  name = "${openfeign.dispatchClient.name}",
        url = "${spring.cloud.dispatchClient.client.config.dispatchClient.url}")
public interface DispatchClient {
        @GetMapping(
                value = "${openfeign.dispatchClient.url.get-all-dispatch}",
                consumes = "application/json")
        ResponseEntity<DispatchResponse> dispatch(@RequestBody DispatchRequest dispatchRequest);
}
