package ru.perminov.foodLiner.mapper;

import org.mapstruct.Mapper;
import ru.perminov.foodLiner.dto.order.OrderDto;
import ru.perminov.foodLiner.dto.order.OrderDtoNew;
import ru.perminov.foodLiner.model.Order;

@Mapper
public interface OrderMapper {

    Order toOrder(OrderDto orderDto);

    Order toOrder(OrderDtoNew orderDtoNew);

    OrderDto toDto(Order order);
}
