package com.amanefer.catalog.api.event.dto;

import lombok.Builder;

import java.time.LocalDateTime;
import java.util.UUID;

@Builder
public record EventResponse(
        UUID id,
        String title,
        String description,
        LocalDateTime startsAt,
        String venueName
) {
}
