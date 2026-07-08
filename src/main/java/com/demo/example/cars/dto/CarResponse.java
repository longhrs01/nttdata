package com.demo.example.cars.dto;

public record CarResponse(
        String id,
        String brand,
        String model,
        String price,
        String status
) {
}
