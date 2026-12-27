package ru.university.voronov.PLJavaN5_2.repository;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.university.voronov.PLJavaN5_2.model.Birthday;
import ru.university.voronov.PLJavaN5_2.model.Event;
import ru.university.voronov.PLJavaN5_2.model.Meeting;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAdjusters;
import java.util.*;

@Repository
public class EventRepositoryImpl implements EventRepository {
    private final NamedParameterJdbcTemplate jdbcTemplate;
    private final String GIFT_DEFAULT = "-";

    public EventRepositoryImpl(NamedParameterJdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    private final RowMapper<Event> rowMapper = (rs, rowNum) -> {
        UUID id = rs.getObject("id", UUID.class);
        String title = rs.getString("title");
        Date date = rs.getObject("date", Date.class);
        String name = rs.getString("name");
        String beginning = rs.getString("beginning");
        String about = rs.getString("about");

        return rs.getBoolean("isBirthday")
                ? new Birthday(id, title, date, name, beginning, about, rs.getString("gift"))
                : new Meeting(id, title, date, name, beginning, about);
    };

    @Override
    public List<Event> getAll() {
        var sql = """
                SELECT e.id, e.title, e.date, e.name, e.beginning, e.about, e.gift, e.isBirthday
                FROM event e;
                """;

        return jdbcTemplate.query(sql, rowMapper);
    }

    @Override
    public Event create(Event event) {
        boolean isBirthday = event instanceof Birthday birthday;
        String gift = isBirthday ? ((Birthday) event).getGift() : GIFT_DEFAULT;
        var sql = """
                INSERT INTO event (id, title, date, name, beginning, about, gift, isBirthday)
                VALUES (:id::UUID, :title, :date::Date, :name, :beginning, :about, :gift, :isBirthday);
                """;

        var params = Map.of("id", event.getId(), "title", event.getTitle(),
                "date", event.getDate(), "name", event.getName(),
                "beginning", event.getBeginning(), "about", event.getAbout(),
                "gift", gift, "isBirthday", isBirthday);
        jdbcTemplate.update(sql, params);
        return event;
    }

    @Override
    public Event update(Event event) {
        String gift = event instanceof Birthday birthday ? birthday.getGift() : GIFT_DEFAULT;
        var sql = """
                UPDATE event
                SET title = :title, date = :date::Date, name = :name, beginning = :beginning, about = :about, gift = :gift
                WHERE id = :id::UUID;
                """;

        var params = Map.of("id", event.getId(), "title", event.getTitle(),
                "date", event.getDate(), "name", event.getName(),
                "beginning", event.getBeginning(), "about", event.getAbout(),
                "gift", gift);
        jdbcTemplate.update(sql, params);
        return event;
    }

    @Override
    public boolean delete(UUID id) {
        var sql = """
                DELETE FROM event
                WHERE id = :id::UUID;
                """;

        var rows = jdbcTemplate.update(sql, Map.of("id", id));
        return rows > 0;
    }

    @Override
    public Optional<Event> getById(UUID id) {
        var sql = """
                SELECT e.id, e.title, e.date, e.name, e.beginning, e.about, e.gift, e.isBirthday
                FROM event e
                WHERE e.id = :id::UUID;
                """;


        return jdbcTemplate.query(sql, Map.of("id", id), rowMapper)
                .stream().findAny();
    }

    @Override
    public List<Event> getByDateDay(Date date) {
        ZoneId zone = ZoneId.of("Europe/Moscow");
        LocalDate localDate = date.toInstant().atZone(zone).toLocalDate();
        Date date1 = Date.from(localDate.atStartOfDay(zone).toInstant());
        Date date2 = Date.from(localDate.atTime(LocalTime.MAX).atZone(zone).toInstant());
        return getByDate(date1, date2);
    }

    @Override
    public List<Event> getByDateMonth(Date date) {
        ZoneId zone = ZoneId.of("Europe/Moscow");
        LocalDate localDate = date.toInstant().atZone(zone).toLocalDate();
        Date date1 = Date.from(localDate.with(TemporalAdjusters.firstDayOfMonth()).atStartOfDay(zone).toInstant());
        Date date2 = Date.from(localDate.with(TemporalAdjusters.lastDayOfMonth()).atTime(LocalTime.MAX).atZone(zone).toInstant());
        return getByDate(date1, date2);
    }

    @Override
    public List<Event> getByDateYear(Date date) {
        ZoneId zone = ZoneId.of("Europe/Moscow");
        LocalDate localDate = date.toInstant().atZone(zone).toLocalDate();
        Date date1 = Date.from(localDate.with(TemporalAdjusters.firstDayOfYear()).atStartOfDay(zone).toInstant());
        Date date2 = Date.from(localDate.with(TemporalAdjusters.lastDayOfYear()).atTime(LocalTime.MAX).atZone(zone).toInstant());
        return getByDate(date1, date2);
    }

    @Override
    public List<Event> getByDate(Date date1, Date date2) {
        var sql = """
                SELECT e.id, e.title, e.date, e.name, e.beginning, e.about, e.gift, e.isBirthday
                FROM event e
                WHERE e.date BETWEEN :date1 AND :date2;
                """;

        return jdbcTemplate.query(sql, Map.of("date1", date1, "date2", date2), rowMapper);
    }
}
