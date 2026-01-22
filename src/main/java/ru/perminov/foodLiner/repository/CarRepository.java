package ru.perminov.foodLiner.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.perminov.foodLiner.model.Car;

import java.util.UUID;

public interface CarRepository extends JpaRepository<Car, UUID> {
}
