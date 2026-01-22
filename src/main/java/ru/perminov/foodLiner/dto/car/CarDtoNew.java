package ru.perminov.foodLiner.dto.car;

import lombok.Builder;

@Builder
public record CarDtoNew(

        String brand,

        String GosNomer
) {
}
