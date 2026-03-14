package SIS4.SIS4.controllers;

import SIS4.SIS4.dto.request.EventCreateDto;
import SIS4.SIS4.dto.response.EventResponseDto;
import SIS4.SIS4.services.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/event")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping("/create")
    public EventResponseDto  create(@Valid @RequestBody EventCreateDto event){
        return eventService.create(event);
    }

    @GetMapping("/{id}")
    public EventResponseDto findById(@PathVariable Long id){
        return eventService.getById(id);
    }

    @GetMapping("/allEvents")
    public List<EventResponseDto> findAllEvents(){
        return eventService.getAllEvents();
    }
}
