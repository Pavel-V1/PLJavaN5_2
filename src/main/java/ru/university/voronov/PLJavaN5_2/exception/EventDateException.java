package ru.university.voronov.PLJavaN5_2.exception;

public class EventDateException extends BusinessException {
    public EventDateException() {
        super("Date is blank");
    }
}
