package com.amanefer.catalog.event.external.clients.payment.impl;

import com.amanefer.catalog.event.dto.PaymentResponse;
import com.amanefer.catalog.event.dto.SeatSelectionRequest;
import com.amanefer.catalog.event.external.clients.payment.PaymentClient;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/api/v1/payments")
public interface PaymentRestClient extends PaymentClient {

    @Override
    @PostExchange
    PaymentResponse pay(@RequestBody SeatSelectionRequest request);
}
