package com.amanefer.catalog.api.event.external.client.payment.impl;

import com.amanefer.catalog.api.event.external.client.payment.PaymentClient;
import com.amanefer.catalog.api.event.dto.PaymentResponse;
import com.amanefer.catalog.api.event.dto.SeatSelectionRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "payment-service",
        url = "${clients.payment-service.base-url}",
        path = "/api/v1/payments"
)
public interface PaymentFeignClient extends PaymentClient {

    @Override
    @PostMapping
    PaymentResponse pay(@RequestBody SeatSelectionRequest request);
}
