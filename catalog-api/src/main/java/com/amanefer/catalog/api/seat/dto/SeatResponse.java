package com.amanefer.catalog.api.seat.dto;

import com.amanefer.catalog.api.seat.status.SeatStatus;
import lombok.Builder;

@Builder
public record SeatResponse(
        Long id,
        int rowNumber,
        int seatNumber,
        SeatStatus status
) {
}
