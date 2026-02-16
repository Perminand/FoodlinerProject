package ru.perminov.foodLiner.mapper;

import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.perminov.foodLiner.dto.car.CarDto;
import ru.perminov.foodLiner.dto.car.CarDtoNew;
import ru.perminov.foodLiner.model.Car;

import java.util.List;

import static org.mapstruct.NullValuePropertyMappingStrategy.IGNORE;

@Mapper(componentModel = "spring")
public interface CarMapper {

    Car toCar(CarDto carDto);

    @Mapping(target = "id", ignore = true)
    Car toCar(CarDtoNew carDtoNew);

    CarDto toDto(Car car);

    List<CarDto> toListDto(List<Car> carList);

    @BeanMapping(nullValuePropertyMappingStrategy = IGNORE)
    void updateCar(Car car, CarDtoNew carDtoNew);

}
