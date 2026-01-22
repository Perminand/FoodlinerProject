package ru.perminov.foodLiner.service;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import ru.perminov.foodLiner.dto.car.CarDto;
import ru.perminov.foodLiner.dto.car.CarDtoNew;
import ru.perminov.foodLiner.mapper.CarMapper;
import ru.perminov.foodLiner.model.Car;
import ru.perminov.foodLiner.repository.CarRepository;

import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
public class CarServiceImpl implements CarService {

    private final CarMapper carMapper;
    private final CarRepository carRepository;

    @Override
    public CarDto createCar(CarDtoNew carDtoNew) {
        Car car = carMapper.toCar(carDtoNew);
        carRepository.save(car);
        return carMapper.toDto(car);
    }

    @Override
    public CarDto getById(UUID id) {
        return null;
    }

    @Override
    public List<CarDto> getAll(int from, int size) {
        return List.of();
    }

    @Override
    public CarDto updateCar(UUID id, CarDtoNew carDtoNew) {
        return null;
    }

    @Override
    public void deleteCar(UUID id) {

    }
}
