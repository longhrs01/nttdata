package com.demo.example.cars.repository;

import com.demo.example.cars.model.Car;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarRepository extends MongoRepository<Car, String> {
    List<Car> findAllByStatus(String status);
    Optional<Car> findByIdAndStatus(String id, String status);
}
