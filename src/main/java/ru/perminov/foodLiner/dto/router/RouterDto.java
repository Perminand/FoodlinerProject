package ru.perminov.foodLiner.dto.router;

import ru.perminov.foodLiner.model.Crew;
import ru.perminov.foodLiner.model.Order;

import java.util.Set;
import java.util.UUID;

public record RouterDto (

        UUID id,

        String name,

        Set<Order>orders,

        Crew crew

) {


}
