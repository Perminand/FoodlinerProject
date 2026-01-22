package ru.perminov.foodLiner.dto;

import java.util.UUID;

public record OrderDto(

        UUID id,

        String name,

        String address,

        Integer weight

) {
}
