package ru.university.voronov.PLJavaN5_2.exception;

public class BirthdayGiftException extends BusinessException {
    public BirthdayGiftException() {
        super("Gift is blank");
    }
}
