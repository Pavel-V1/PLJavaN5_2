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
            @RequestParam() @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam() @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to
    ) {
        return eventService.getByDate(from, to);
    }

    @GetMapping("/date")
    public List<Event> getByDate(
            @RequestParam() @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Integer year
    ) {
        return eventService.getByDateYear(LocalDateTime.of(year, 1, 1, 0, 0, 0, 0));
    }

    @GetMapping("/date")
    public List<Event> getByDate(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Integer year,
            @RequestParam() @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Integer month
    ) {
        if (year == null) year = LocalDateTime.now().getYear();
        return eventService.getByDateMonth(LocalDateTime.of(year, month, 1, 0, 0, 0, 0));
    }

    @GetMapping("/date")
    public List<Event> getByDate(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Integer year,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Integer month,
            @RequestParam() @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Integer day
    ) {
        if (year == null) year = LocalDateTime.now().getYear();
        if (month == null) month = LocalDateTime.now().getMonthValue();
        return eventService.getByDateDay(LocalDateTime.of(year, month, day, 0, 0, 0, 0));
    }
}
