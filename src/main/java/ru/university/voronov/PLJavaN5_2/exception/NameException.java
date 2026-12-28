package ru.university.voronov.PLJavaN5_2.exception;

public class NameException extends BusinessException {
    public NameException() {
        super("Name is blank");
    }
}
