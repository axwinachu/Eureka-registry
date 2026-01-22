package com.example.employee_service;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class AddressController {

    private final WebClient.Builder webClientBuilder;

    @GetMapping("/user/{userId}/addresses")
    public List<?> getUserAddresses(@PathVariable Integer userId) {

        return webClientBuilder.build()
                .get()
                .uri("http://ADDRESS-SERVICE/addresses/user/{id}", userId)
                .retrieve()
                .bodyToFlux(String.class)
                .collectList()
                .block();
    }
}
