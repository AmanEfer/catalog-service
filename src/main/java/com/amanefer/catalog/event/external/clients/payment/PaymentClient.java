package com.amanefer.catalog.event.external.clients.payment;

import com.amanefer.catalog.event.dto.PaymentResponse;
import com.amanefer.catalog.event.dto.SeatSelectionRequest;

public interface PaymentClient {

    PaymentResponse pay(SeatSelectionRequest request);
}
