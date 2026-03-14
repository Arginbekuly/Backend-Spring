package SIS4.SIS4.mapper;


import SIS4.SIS4.domain.Event;
import SIS4.SIS4.dto.request.EventCreateDto;
import SIS4.SIS4.dto.response.EventResponseDto;
import org.mapstruct.Mapper;

import java.util.List;
@Mapper(componentModel = "spring")
public interface EventMapper {
    Event toEvent(EventCreateDto dto);
    EventResponseDto toEventResponseDto(Event event);
    List<EventResponseDto> toEventResponseDtoList(List<Event> events);

}


