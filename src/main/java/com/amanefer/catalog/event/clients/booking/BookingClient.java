package com.amanefer.catalog.event.clients.booking;

import com.amanefer.catalog.event.dto.SeatSelectionRequest;

public interface BookingClient {

    boolean holdSeat(SeatSelectionRequest request);
}
