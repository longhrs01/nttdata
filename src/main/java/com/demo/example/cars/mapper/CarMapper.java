package com.demo.example.cars.mapper;

import com.demo.example.cars.dto.CarResponse;
import com.demo.example.cars.model.Car;
import org.springframework.stereotype.Component;

@Component
public class CarMapper {
    public CarResponse toResponse(Car car) {
        return new CarResponse(
                car.getId(),
                car.getBrand(),
                car.getModel(),
                car.getPrice(),
                car.getStatus()
        );
    }
}
