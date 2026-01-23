package com.amanefer.catalog.api.event.external.client.payment.impl;

import com.amanefer.catalog.api.event.external.client.payment.PaymentClient;
import com.amanefer.catalog.api.event.dto.PaymentResponse;
import com.amanefer.catalog.api.event.dto.SeatSelectionRequest;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/api/v1/payments")
public interface PaymentRestClient extends PaymentClient {

    @Override
    @PostExchange
    PaymentResponse pay(@RequestBody SeatSelectionRequest request);
}
