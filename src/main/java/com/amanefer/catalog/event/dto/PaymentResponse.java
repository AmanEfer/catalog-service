package com.amanefer.catalog.event.dto;

import lombok.Builder;

import java.util.UUID;

@Builder
public record PaymentResponse(
        UUID orderId,
        boolean isPaymentSuccess
) {
}
