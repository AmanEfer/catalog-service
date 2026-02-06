package com.amanefer.catalog.exception;

import org.springframework.http.HttpStatus;

public class EventNotFoundException extends BaseCatalogException {

    public EventNotFoundException(String message) {
        super(message, HttpStatus.NOT_FOUND, "Ticket not found");
    }
}
