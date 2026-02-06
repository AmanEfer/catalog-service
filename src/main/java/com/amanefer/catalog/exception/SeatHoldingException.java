package com.amanefer.catalog.exception;

import org.springframework.http.HttpStatus;

public class SeatHoldingException extends BaseCatalogException {

    public SeatHoldingException(String message) {
        super(message, HttpStatus.BAD_REQUEST, "Seat not hold");
    }
}
