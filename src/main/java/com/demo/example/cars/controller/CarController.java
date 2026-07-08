package com.demo.example.cars.controller;

import com.demo.example.cars.dto.CarResponse;
import com.demo.example.cars.model.Car;
import com.demo.example.cars.service.CarService;
import java.util.List;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/")
public class CarController {

  private final CarService carService;

  @GetMapping("/car")
  public ResponseEntity<List<CarResponse>> listCars() {
    return ResponseEntity.ok(carService.listCar());
  }

  @GetMapping("/car/{id}")
  public ResponseEntity<CarResponse> getCars(@PathVariable String id) {
    CarResponse car = carService.getCar(id);
    return car != null
            ? ResponseEntity.ok(car)
            : ResponseEntity.notFound().build();
  }

  @PutMapping("/car/{id}")
  public ResponseEntity<Boolean> deleteCars(@PathVariable String id) {
    boolean deleted = carService.deleteCarById(id);

    return deleted
            ? ResponseEntity.noContent().build()
            : ResponseEntity.notFound().build();
  }

}
