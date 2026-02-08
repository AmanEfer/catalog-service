package com.amanefer.catalog.exception;

import org.springframework.http.HttpStatus;

public class TicketPaidException extends BaseCatalogException {

    public TicketPaidException(String message) {
        super(message, HttpStatus.CONFLICT, "Ticket was paid");
    }
}
