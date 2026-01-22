package ru.perminov.foodLiner.dto.driver;

import jakarta.validation.constraints.NotBlank;

public record DriverDtoNew(

        @NotBlank
        String name

        ) {
}
