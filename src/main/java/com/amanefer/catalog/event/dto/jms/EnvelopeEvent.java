package com.amanefer.catalog.event.dto.jms;

import lombok.Builder;

import java.time.Instant;

@Builder
public record EnvelopeEvent<T extends BaseEvent>(
        T payload,
        Instant createdAt
) {
}
