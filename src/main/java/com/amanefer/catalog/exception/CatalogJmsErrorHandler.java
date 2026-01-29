package com.amanefer.catalog.exception;

import lombok.extern.slf4j.Slf4j;
import org.springframework.util.ErrorHandler;

@Slf4j
public class CatalogJmsErrorHandler implements ErrorHandler {

    @Override
    public void handleError(Throwable t) {
        Throwable cause = getRootCause(t);

        if (cause instanceof CatalogException ex) {
            log.warn("Catalog exception: message={}", ex.getMessage());
            return;
        }

        log.error("Error occurred while processing JMS message", t);

        throw new RuntimeException(t);
    }

    private Throwable getRootCause(Throwable t) {
        Throwable cause = t;

        while (cause.getCause() != null) {
            cause = cause.getCause();
        }
        return cause;
    }
}
