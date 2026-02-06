package com.amanefer.catalog.exception;

public record ErrorDto(
        int status,
        String code,
        Object details
) {
}
