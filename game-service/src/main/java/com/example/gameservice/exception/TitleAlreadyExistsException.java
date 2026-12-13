package com.example.gameservice.exception;

public class TitleAlreadyExistsException extends RuntimeException {

    public TitleAlreadyExistsException(String message) {
        super(message);
    }
}
