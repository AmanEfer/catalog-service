package com.amanefer.catalog.event.external.booking;

import com.amanefer.common.dto.SeatSelectionRequest;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/api/v1/bookings")
public interface BookingHttpClient {

    @PostExchange
    boolean holdSeat(@RequestBody SeatSelectionRequest request);
}