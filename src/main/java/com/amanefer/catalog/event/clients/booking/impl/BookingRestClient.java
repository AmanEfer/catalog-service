package com.amanefer.catalog.event.clients.booking.impl;

import com.amanefer.catalog.event.clients.booking.BookingClient;
import com.amanefer.catalog.event.dto.SeatSelectionRequest;
import com.amanefer.catalog.seat.dto.SeatHold;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import java.util.Optional;
import java.util.UUID;

@HttpExchange("/api/v1/bookings")
public interface BookingRestClient extends BookingClient {

    @Override
    @PostExchange
    boolean holdSeat(@RequestBody SeatSelectionRequest request);

    @Override
    @GetExchange("/events/{eventId}/seats/{seatId}")
    Optional<SeatHold> getSeatHold(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId
    );

    @Override
    @DeleteExchange("/events/{eventId}/seats/{seatId}")
    void releaseSeat(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId
    );
}