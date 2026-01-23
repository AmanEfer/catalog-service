package com.amanefer.catalog.api.event.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record PaymentResponse(
        UUID orderId,
        boolean isPaymentSuccess
) {
}
