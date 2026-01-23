package com.amanefer.catalog.api.event.external.client.booking.impl;

import com.amanefer.catalog.api.event.external.client.booking.BookingClient;
import com.amanefer.catalog.api.event.dto.SeatSelectionRequest;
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
