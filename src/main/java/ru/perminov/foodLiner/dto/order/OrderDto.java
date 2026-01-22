package ru.perminov.foodLiner.dto.order;

import java.util.UUID;

public record OrderDto(

        UUID id,

        String name,

        String address,

        Integer weight

) {
}
