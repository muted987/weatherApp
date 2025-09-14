package com.muted987.exceptions;

public class NotUniqueUserException extends RuntimeException {
    public NotUniqueUserException(String message) {
        super(message);
    }
}
