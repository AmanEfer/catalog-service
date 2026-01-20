package com.amanefer.catalog.event.external.booking;

import com.amanefer.common.booking.SeatHoldRequest;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import java.util.UUID;

@HttpExchange("/api/v1/bookings")
public interface BookingHttpClient {

    @PostExchange("/events/{eventId}/seats/{seatId}/hold")
    boolean holdSeat(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId,
            @RequestBody SeatHoldRequest request
    );
}