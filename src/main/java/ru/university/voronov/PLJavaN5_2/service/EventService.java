package ru.university.voronov.PLJavaN5_2.service;

import org.springframework.stereotype.Service;
import ru.university.voronov.PLJavaN5_2.api.CreateEventRequest;
import ru.university.voronov.exception.*;
import ru.university.voronov.PLJavaN5_2.model.Event;
import ru.university.voronov.PLJavaN5_2.repository.EventRepository;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event create(CreateEventRequest request) {
        if (request.getTitle().isBlank()) {

        }
    }
}
