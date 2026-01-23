package com.amanefer.catalog.api.event.external.client.booking;


import com.amanefer.catalog.api.event.dto.SeatSelectionRequest;

public interface BookingClient {

    boolean holdSeat(SeatSelectionRequest request);
}
