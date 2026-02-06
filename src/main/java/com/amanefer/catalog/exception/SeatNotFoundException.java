package com.amanefer.catalog.exception;

import org.springframework.http.HttpStatus;

public class SeatNotFoundException extends BaseCatalogException {

    public SeatNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "Seat not found");
    }
}
