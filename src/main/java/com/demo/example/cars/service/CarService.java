package com.demo.example.cars.service;

import com.demo.example.cars.dto.CarResponse;
import com.demo.example.cars.model.Car;
import java.util.List;

public interface CarService {
   List<CarResponse> listCar();
   CarResponse getCar(String id);
   boolean deleteCarById(String id);
}
