package ru.university.voronov.PLJavaN5_2.service;

import org.springframework.stereotype.Service;
import ru.university.voronov.PLJavaN5_2.api.CreateEventRequest;
import ru.university.voronov.PLJavaN5_2.api.UpdateEventRequest;
import ru.university.voronov.PLJavaN5_2.exception.*;
import ru.university.voronov.PLJavaN5_2.model.Birthday;
import ru.university.voronov.PLJavaN5_2.model.Event;
import ru.university.voronov.PLJavaN5_2.model.Meeting;
import ru.university.voronov.PLJavaN5_2.repository.EventRepository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class EventService {
    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public Event create(CreateEventRequest request) {
        UUID id = UUID.randomUUID();
        String title = request.getTitle();
        LocalDateTime date = request.getDate();
        String name = request.getName();
        String beginning = request.getBeginning();
        String about = request.getAbout();
        String gift = request.getGift();
        Event event;
        if (request.isBirthday()) {
            event = new Birthday(id, title, date, name, beginning, about, gift);
        } else {
            event = new Meeting(id, title, date, name, beginning, about);
        }
        check(event);
        return eventRepository.create(event);
    }

    public Event update(UUID id, UpdateEventRequest request) {
        check(request);

        return eventRepository.getById(id)
                .map(event -> {
                    event.setTitle(request.getTitle());
                    event.setDate(request.getDate());
                    event.setName(request.getName());
                    event.setBeginning(request.getBeginning());
                    event.setAbout(request.getAbout());
                    if (event instanceof Birthday birthday) {
                        String gift = request.getGift();
                        if (gift.isBlank()) {
                            throw new GiftException();
                        }
                        birthday.setGift(gift);
                    }
                    return eventRepository.update(event);
                })
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    public boolean deleteById(UUID id) {
        return eventRepository.getById(id)
                .map(event -> eventRepository.delete(id))
                .orElseThrow(() -> new EventNotFoundException(id));
    }

    public Optional<Event> getById(UUID id) {
        return eventRepository.getById(id);
    }

    public List<Event> getByDateDay(LocalDateTime date) {
        return eventRepository.getByDateDay(date);
    }

    public List<Event> getByDateMonth(LocalDateTime date) {
        return eventRepository.getByDateMonth(date);
    }

    public List<Event> getByDateYear(LocalDateTime date) {
        return eventRepository.getByDateYear(date);
    }

    public List<Event> getByDate(LocalDateTime date1, LocalDateTime date2) {
        return eventRepository.getByDate(date1, date2);
    }

    public List<Event> getAll() {
        return eventRepository.getAll();
    }

    private void check(Event event) {
        if (event.getTitle().isBlank()) {
            throw new TitleException();
        } else if (event.getDate() == null) {
            throw new DateException();
        } else if (event.getName().isBlank()) {
            throw new NameException();
        } else if (event instanceof Birthday birthday && birthday.getGift().isBlank()) {
            throw new GiftException();
        } else if (event.getBeginning().isBlank()) {
            event.setBeginning(event.getDate().toString());
        }
        if (event.getAbout().isBlank()) {
            event.setAbout("-");
        }
    }

    private void check(UpdateEventRequest request) {
        if (request.getTitle().isBlank()) {
            throw new TitleException();
        } else if (request.getDate() == null) {
            throw new DateException();
        } else if (request.getName().isBlank()) {
            throw new NameException();
        } else if (request.getBeginning().isBlank()) {
            request.setBeginning(request.getDate().toString());
        }
        if (request.getAbout().isBlank()) {
            request.setAbout("-");
        }
    }
}
