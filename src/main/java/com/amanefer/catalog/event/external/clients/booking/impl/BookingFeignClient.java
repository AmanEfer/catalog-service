package com.amanefer.catalog.event.external.clients.booking.impl;

import com.amanefer.catalog.event.dto.SeatSelectionRequest;
import com.amanefer.catalog.event.external.clients.booking.BookingClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
        name = "booking-service",
        url = "${clients.booking-service.base-url}",
        path = "/api/v1/bookings"
)
public interface BookingFeignClient extends BookingClient {

    @Override
    @PostMapping
    boolean holdSeat(@RequestBody SeatSelectionRequest request);
}
