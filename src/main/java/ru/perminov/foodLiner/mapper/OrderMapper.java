package ru.perminov.foodLiner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.perminov.foodLiner.dto.order.OrderDto;
import ru.perminov.foodLiner.dto.order.OrderDtoNew;
import ru.perminov.foodLiner.model.Order;

@Mapper
public interface OrderMapper {

    Order toOrder(OrderDto orderDto);

    @Mapping(target = "id", ignore = true)
    Order toOrder(OrderDtoNew orderDtoNew);

    OrderDto toDto(Order order);
}
