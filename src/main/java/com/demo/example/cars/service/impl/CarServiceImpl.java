package com.demo.example.cars.service.impl;

import com.demo.example.cars.dto.CarResponse;
import com.demo.example.cars.mapper.CarMapper;
import com.demo.example.cars.model.Car;
import com.demo.example.cars.repository.CarRepository;
import com.demo.example.cars.service.CarService;
import java.util.List;
import java.util.NoSuchElementException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@RequiredArgsConstructor
@Service
public class CarServiceImpl implements CarService {

  private final CarRepository carsRepository;
  private final CarMapper carMapper;

  private static final String ACTIVE_STATUS = "1";
  private static final String INACTIVE_STATUS = "0";

  @Override
  public List<CarResponse> listCar() {
    return carsRepository.findAllByStatus(ACTIVE_STATUS)
            .stream()
            .map(carMapper::toResponse)
            .toList();
  }

  @Override
  public CarResponse getCar(String id) {
    return carsRepository.findByIdAndStatus(id,ACTIVE_STATUS)
            .map(carMapper::toResponse)
            .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Car with id " + id + " not found"
            ));
  }

  @Override
  public boolean deleteCarById(String id) {
    Car car = carsRepository.findByIdAndStatus(id,ACTIVE_STATUS).orElse(null);
    if(car == null) {
      return false;
    }

    car.setStatus(INACTIVE_STATUS);
    carsRepository.save(car);
    return true;
  }

}
