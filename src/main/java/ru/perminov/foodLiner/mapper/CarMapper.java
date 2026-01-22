package ru.perminov.foodLiner.mapper;

import org.mapstruct.Mapper;
import ru.perminov.foodLiner.dto.car.CarDto;
import ru.perminov.foodLiner.dto.car.CarDtoNew;
import ru.perminov.foodLiner.model.Car;

@Mapper(componentModel = "spring")
public interface CarMapper {

    Car toCar(CarDto carDto);

    Car toCar(CarDtoNew carDtoNew);

    CarDto toDto(Car car);
}
