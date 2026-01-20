package com.amanefer.catalog.event.external.payment;

import com.amanefer.common.dto.SeatSelectionRequest;
import com.amanefer.common.payment.PaymentResponse;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/api/v1/payments")
public interface PaymentHttpClient {

    @PostExchange
    PaymentResponse pay(@RequestBody SeatSelectionRequest request);
}
