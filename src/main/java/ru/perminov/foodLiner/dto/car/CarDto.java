package ru.perminov.foodLiner.dto.car;

import lombok.Builder;

import java.util.UUID;

@Builder
public record CarDto(

        UUID id,

        String brand,

        String model,

        String gosNomer
) {
}
