package com.amanefer.catalog.event.artemis.dto;

import lombok.Builder;

import java.time.Instant;

@Builder
public record EnvelopeEvent(
        String type,
        Object payload,
        Instant createdAt
) {
}
