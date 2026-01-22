package com.amanefer.catalog.event.external.clients.payment;

import com.amanefer.common.dto.SeatSelectionRequest;
import com.amanefer.common.payment.PaymentResponse;

public interface PaymentClient {

    PaymentResponse pay(SeatSelectionRequest request);
}
