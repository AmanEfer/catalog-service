package com.amanefer.catalog.event.external.clients.booking.impl;

import com.amanefer.catalog.event.external.clients.booking.BookingClient;
import com.amanefer.common.dto.SeatSelectionRequest;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/api/v1/bookings")
public interface BookingRestClient extends BookingClient {

    @Override
    @PostExchange
    boolean holdSeat(@RequestBody SeatSelectionRequest request);
}