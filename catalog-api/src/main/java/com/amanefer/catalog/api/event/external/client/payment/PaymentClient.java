package com.amanefer.catalog.api.event.external.client.payment;


import com.amanefer.catalog.api.event.dto.PaymentResponse;
import com.amanefer.catalog.api.event.dto.SeatSelectionRequest;

public interface PaymentClient {

    PaymentResponse pay(SeatSelectionRequest request);
}
