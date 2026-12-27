package ru.university.voronov.PLJavaN5_2.exception;

public class EventNameException extends BusinessException {
    public EventNameException() {
        super("Name is blank");
    }
}
