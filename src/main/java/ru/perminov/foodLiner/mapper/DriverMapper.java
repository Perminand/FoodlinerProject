package ru.perminov.foodLiner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.perminov.foodLiner.dto.driver.DriverDto;
import ru.perminov.foodLiner.dto.driver.DriverDtoNew;
import ru.perminov.foodLiner.model.Driver;

@Mapper
public interface DriverMapper {

    Driver toDriver(DriverDto driverDto);

    @Mapping(target = "id", ignore = true)
    Driver toDriver(DriverDtoNew driverDtoNew);

    DriverDto toDto(Driver driver);
}
