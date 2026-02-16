package ru.perminov.foodLiner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.perminov.foodLiner.dto.router.RouterDto;
import ru.perminov.foodLiner.dto.router.RouterDtoNew;
import ru.perminov.foodLiner.model.Router;

@Mapper(componentModel = "spring", uses = {OrderMapper.class, CrewMapper.class})
public interface RouterMapper {

    Router toRouter(RouterDto routerDto);

    @Mapping(target = "id", ignore = true)
    Router toRouter(RouterDtoNew routerDtoNew);

    RouterDto toDto(Router router);
}
