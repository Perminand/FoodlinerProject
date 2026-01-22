package ru.perminov.foodLiner.dto.crew;

import lombok.Builder;
import ru.perminov.foodLiner.model.Car;
import ru.perminov.foodLiner.model.Driver;

import java.util.UUID;

@Builder
public record CrewDto (

        UUID id,

        Driver driver,

        Car car

) {

}
