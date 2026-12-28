package ru.university.voronov.PLJavaN5_2.model;

import java.time.LocalDateTime;
import java.util.UUID;

public class Meeting extends Event {

    public Meeting(UUID id, String title, LocalDateTime date, String name, String beginning, String about) {
        this.setId(id);
        this.setTitle(title);
        this.setDate(date);
        this.setName(name);
        this.setBeginning(beginning);
        this.setAbout(about);
    }
}
