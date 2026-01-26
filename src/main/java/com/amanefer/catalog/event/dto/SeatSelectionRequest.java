package com.amanefer.catalog.event.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record SeatSelectionRequest(
        UUID userId,
        UUID eventId,
        Long seatId
) {
}
