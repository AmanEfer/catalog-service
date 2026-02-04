package com.amanefer.catalog.event.dto.jms;

import com.fasterxml.jackson.annotation.JsonTypeName;
import lombok.Builder;

import java.time.Instant;
import java.util.UUID;

@Builder
@JsonTypeName("ORDER_PAID")
public record OrderPaidEvent(
        UUID orderId,
        UUID userId,
        UUID eventId,
        Long seatId,
        Instant paidAt
) implements BaseEvent {
}
