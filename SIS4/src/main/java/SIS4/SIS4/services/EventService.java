package SIS4.SIS4.services;

import SIS4.SIS4.domain.Event;
import SIS4.SIS4.dto.request.EventCreateDto;
import SIS4.SIS4.dto.response.EventResponseDto;
import SIS4.SIS4.exception.NotFoundException;
import SIS4.SIS4.mapper.EventMapper;
import SIS4.SIS4.repository.EventRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import java.util.List;
@Slf4j


@Service
@RequiredArgsConstructor
public class EventService {
    private final EventRepository eventRepository;
    private final EventMapper eventMapper;


    private Event eventExist(Long id){
        return eventRepository.findById(id)
                .orElseThrow(
                        ()-> {
                            log.warn("Event not found with id {}", id);
                            return new NotFoundException("Event with  id " + id + " not found");
                        }
                );
    }

    public EventResponseDto create(EventCreateDto dto){
        Event event = eventMapper.toEvent(dto);
        Event saved = eventRepository.save(event);

        log.info("Event created with title {}", saved.getTitle());
        return eventMapper.toEventResponseDto(saved);
    }

    public EventResponseDto getById(Long id){
        Event exist = eventExist(id);

        log.debug("Getting event with id {}", exist.getId());
        return eventMapper.toEventResponseDto(exist);
    }

    public List<EventResponseDto> getAllEvents(){
        List<Event> events = eventRepository.findAll();

        log.debug("Getting all events with size {}", events.size());
        return eventMapper.toEventResponseDtoList(events);
    }
}
