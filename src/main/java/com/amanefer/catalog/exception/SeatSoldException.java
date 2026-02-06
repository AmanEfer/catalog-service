package com.amanefer.catalog.exception;

import org.springframework.http.HttpStatus;

public class SeatSoldException extends BaseCatalogException {

    public SeatSoldException(String message) {
        super(message, HttpStatus.CONFLICT, "Seat sold");
    }
}
