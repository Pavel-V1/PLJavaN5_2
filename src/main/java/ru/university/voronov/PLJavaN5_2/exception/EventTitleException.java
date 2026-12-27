package ru.university.voronov.PLJavaN5_2.exception;

public class EventTitleException extends BusinessException {
    public EventTitleException() {
        super("Title is blank");
    }
}
