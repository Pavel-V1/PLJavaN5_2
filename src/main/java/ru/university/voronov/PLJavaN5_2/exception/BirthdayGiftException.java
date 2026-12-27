package ru.university.voronov.PLJavaN5_2.exception;

public class GiftException extends BusinessException {
    public BirthdayGiftException() {
        super("Gift is blank");
    }
}
