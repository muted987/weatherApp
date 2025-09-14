package com.muted987.exceptions;


import lombok.Getter;

@Getter
public class NotUniqueLocationException extends RuntimeException {

    private final String locationName;

    public NotUniqueLocationException(String message, String locationName) {
        super(message);
        this.locationName = locationName;
    }
}
