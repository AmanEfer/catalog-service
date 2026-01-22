package com.amanefer.catalog.event.external.clients.booking;

import com.amanefer.common.dto.SeatSelectionRequest;

public interface BookingClient {

    boolean holdSeat(SeatSelectionRequest request);
}
