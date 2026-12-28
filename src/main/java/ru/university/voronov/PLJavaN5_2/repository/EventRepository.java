package ru.university.voronov.PLJavaN5_2.repository;

import ru.university.voronov.PLJavaN5_2.model.Event;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EventRepository {

    List<Event> getAll();

    Event create(Event event);

    Event update(Event event);

    boolean delete(UUID id);

    Optional<Event> getById(UUID id);

    List<Event> getByDateDay(LocalDateTime date);  // За один день.

    List<Event> getByDateMonth(LocalDateTime date);  // За один месяц.

    List<Event> getByDateYear(LocalDateTime date);  // За один год.

    List<Event> getByDate(LocalDateTime date1, LocalDateTime date2);  // Указывается конкретный период.
}
