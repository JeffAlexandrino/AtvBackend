package AtividadeBackend.demo;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface EventMapper {
    EventDTO toDto(Event entity);
    Event toEntity(EventDTO dto);
}