package ru.university.voronov.PLJavaN5_2.repository;

import ru.university.voronov.PLJavaN5_2.model.Event;

import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface EventRepository {

    List<Event> getAll();

    Event create(Event event);

    Event update(Event event);

    boolean delete(UUID id);

    Optional<Event> getById(UUID id);

    List<Event> getByDateDay(Date date);  // За один день.

    List<Event> getByDateMonth(Date date);  // За один месяц.

    List<Event> getByDateYear(Date date);  // За один год.

    List<Event> getByDate(Date date1, Date date2);  // Указывается конкретный период.
}
