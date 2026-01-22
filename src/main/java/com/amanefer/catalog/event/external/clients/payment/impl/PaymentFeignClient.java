package com.amanefer.catalog.event.external.clients.payment.impl;

import com.amanefer.catalog.event.external.clients.payment.PaymentClient;
import com.amanefer.common.dto.SeatSelectionRequest;
import com.amanefer.common.payment.PaymentResponse;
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
