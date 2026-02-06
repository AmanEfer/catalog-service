package com.amanefer.catalog.exception;

import org.springframework.http.HttpStatus;

public class TicketProcessingException extends BaseCatalogException {

    public TicketProcessingException(String message) {
        super(message, HttpStatus.CONFLICT, "Ticket processed");
    }
}
