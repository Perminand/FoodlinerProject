package ru.perminov.foodLiner.dto.car;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;

@Builder
public record CarDtoNew(

        @NotBlank
        String brand,

        String model,

        @NotNull
        @NotBlank
        String gosNomer
) {
}
