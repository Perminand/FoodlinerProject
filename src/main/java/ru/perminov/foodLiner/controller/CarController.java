package ru.perminov.foodLiner.controller;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import ru.perminov.foodLiner.dto.car.CarDto;
import ru.perminov.foodLiner.dto.car.CarDtoNew;
import ru.perminov.foodLiner.service.CarService;

import java.util.List;
import java.util.UUID;

@Slf4j
@RestController
@AllArgsConstructor
@RequestMapping("/v1/car")
@Validated
public class CarController {

    private final CarService carService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CarDto createCar(@RequestBody @Valid CarDtoNew carDtoNew) {
        log.info("Creating a new car {}", carDtoNew);
        return carService.createCar(carDtoNew);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CarDto getById(@PathVariable UUID id) {
        log.info("Getting a car by ID {}", id);
        return carService.getById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<CarDto> getAll(@RequestParam(defaultValue = "0") @Min(0) int from,
                               @RequestParam(defaultValue = "10") @Positive int size) {

        log.info("Getting all car from: {}, size: {}", from, size);
        return carService.getAll(from, size);
    }

    @PatchMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CarDto updateCar(UUID id, CarDtoNew carDtoNew) {
        log.info("Updating a car by ID {}, {}", id, carDtoNew);
        return carService.updateCar(id, carDtoNew);
    }

    public void deleteCar(UUID id) {
        log.info("Deleting car by ID: {}", id);
        carService.deleteCar(id);
    }

}
