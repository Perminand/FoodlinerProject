package ru.perminov.foodLiner.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import ru.perminov.foodLiner.dto.crew.CrewDto;
import ru.perminov.foodLiner.dto.crew.CrewDtoNew;
import ru.perminov.foodLiner.model.Crew;

@Mapper(componentModel = "spring", uses = {CarMapper.class, DriverMapper.class})
public interface CrewMapper {

    Crew toCrew(CrewDto crewDto);

    @Mapping(target = "id", ignore = true)
    Crew toCrew(CrewDtoNew crewDtoNew);

    CrewDto toDto(Crew crew);
}
