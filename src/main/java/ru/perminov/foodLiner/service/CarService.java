package ru.perminov.foodLiner.service;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import ru.perminov.foodLiner.dto.car.CarDto;
import ru.perminov.foodLiner.dto.car.CarDtoNew;

import java.util.List;
import java.util.UUID;

public interface CarService {
    CarDto createCar(CarDtoNew carDtoNew);

    CarDto getById(UUID id);

    List<CarDto> getAll(int from, int size);

    CarDto updateCar(UUID id, CarDtoNew carDtoNew);

    void deleteCar(UUID id);
}
