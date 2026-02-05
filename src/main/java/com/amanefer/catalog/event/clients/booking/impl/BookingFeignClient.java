package com.amanefer.catalog.event.clients.booking.impl;

import com.amanefer.catalog.event.clients.booking.BookingClient;
import com.amanefer.catalog.event.dto.SeatSelectionRequest;
import com.amanefer.catalog.seat.dto.SeatHold;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.Optional;
import java.util.UUID;

@FeignClient(
        name = "booking-service",
        url = "${clients.booking-service.base-url}",
        path = "/api/v1/bookings"
)
public interface BookingFeignClient extends BookingClient {

    @Override
    @PostMapping
    boolean holdSeat(@RequestBody SeatSelectionRequest request);

    @Override
    @GetMapping("/events/{eventId}/seats/{seatId}")
    Optional<SeatHold> getSeatHold(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId
    );

    @Override
    @DeleteMapping("/events/{eventId}/seats/{seatId}")
    void releaseSeat(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId
    );
}
