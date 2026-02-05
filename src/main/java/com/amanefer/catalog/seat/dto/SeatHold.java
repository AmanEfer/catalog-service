package com.amanefer.catalog.seat.dto;

import java.time.Instant;
import java.util.UUID;

public record SeatHold(
        UUID userId,
        Instant holdAt
) {
}
