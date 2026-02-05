package com.amanefer.catalog.event.clients.booking;

import com.amanefer.catalog.event.dto.SeatSelectionRequest;
import com.amanefer.catalog.seat.dto.SeatHold;

import java.util.Optional;
import java.util.UUID;

public interface BookingClient {

    boolean holdSeat(SeatSelectionRequest request);

    Optional<SeatHold> getSeatHold(UUID eventId, Long seatId);

    void releaseSeat(UUID eventId, Long seatId);
}
