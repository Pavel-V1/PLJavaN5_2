package ru.university.voronov.PLJavaN5_2.controller;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.university.voronov.PLJavaN5_2.api.CreateEventRequest;
import ru.university.voronov.PLJavaN5_2.api.UpdateEventRequest;
import ru.university.voronov.PLJavaN5_2.model.Event;
import ru.university.voronov.PLJavaN5_2.service.EventService;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/event")
public class EventController {
    private final EventService eventService;

    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping("/all")
    public List<Event> getAll() {
        return eventService.getAll();
    }

    @PostMapping
    public Event create(@RequestBody CreateEventRequest request) {
        return eventService.create(request);
    }

    @PutMapping("/{id}")
    public Event update(@PathVariable UUID id, @RequestBody UpdateEventRequest request) {
        return eventService.update(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable UUID id) {
        eventService.deleteById(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public Optional<Event> getById(@PathVariable UUID id) {
        return eventService.getById(id);
    }

    @GetMapping("/date")
    public List<Event> getByDate(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime year,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime month,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime day
            ) {
        if (from != null && to != null) {
            return eventService.getByDate(from, to);
        }
        if (day != null) {
            return eventService.getByDateDay(day);
        }
        if (month != null) {
            return eventService.getByDateMonth(month);
        }
        if (year != null) {
            return eventService.getByDateYear(year);
        }
        return eventService.getAll();
    }
}
