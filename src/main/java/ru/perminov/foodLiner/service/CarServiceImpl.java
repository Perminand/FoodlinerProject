package ru.perminov.foodLiner.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Transactional;
import ru.perminov.foodLiner.dto.car.CarDto;
import ru.perminov.foodLiner.dto.car.CarDtoNew;
import ru.perminov.foodLiner.exception.NotFoundException;
import ru.perminov.foodLiner.mapper.CarMapper;
import ru.perminov.foodLiner.model.Car;
import ru.perminov.foodLiner.repository.CarRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true, isolation = Isolation.REPEATABLE_READ)
public class CarServiceImpl implements CarService {

    private final CarMapper carMapper;
    private final CarRepository carRepository;

    @Override
    @Transactional
    public CarDto createCar(CarDtoNew carDtoNew) {
        Car car = carMapper.toCar(carDtoNew);
        carRepository.save(car);
        return carMapper.toDto(car);
    }

    @Override
    public CarDto getById(UUID id) {
        return carMapper.toDto(carRepository.findById(id).orElseThrow(()-> new NotFoundException("No car by id: " + id)));
    }

    @Override
    public List<CarDto> getAll(int from, int size) {
        int page = from / size;
        PageRequest pageRequest = PageRequest.of(page, size);
        Page<Car> carPage = carRepository.findAll(pageRequest);

        if (carPage.isEmpty()) {
            log.info("Нет автомобилей для вывода");
            return new ArrayList<>();
        }

        List<Car> carList = carPage.getContent();
        return carMapper.toListDto(carList);
    }

    @Override
    public CarDto updateCar(UUID id, CarDtoNew carDtoNew) {
        Car car = carRepository.findById(id).orElseThrow(() -> new NotFoundException("No car by id: " + id));
        carMapper.updateCar(car, carDtoNew);
        carRepository.save(car);
        return carMapper.toDto(car);
    }

    @Override
    public void deleteCar(UUID id) {
        Car car = carRepository.findById(id).orElseThrow(() -> new NotFoundException("No car by id: " + id));
        carRepository.deleteById(id);
    }
}
