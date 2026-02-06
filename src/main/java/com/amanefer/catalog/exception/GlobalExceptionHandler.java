package com.amanefer.catalog.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(BaseCatalogException.class)
    public ResponseEntity<ErrorDto> handleCatalogExceptions(BaseCatalogException ex) {
        var errorDto = new ErrorDto(
                ex.getStatus().value(),
                ex.getCode(),
                ex.getMessage()
        );

        return ResponseEntity.status(ex.getStatus()).body(errorDto);
    }
}
