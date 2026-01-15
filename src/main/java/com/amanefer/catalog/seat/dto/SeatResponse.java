package com.amanefer.catalog.seat.dto;

import com.amanefer.catalog.seat.model.SeatStatus;
import lombok.Builder;

@Builder
public record SeatResponse(
        Long id,
        int rowNumber,
        int seatNumber,
        SeatStatus status
) {
}
