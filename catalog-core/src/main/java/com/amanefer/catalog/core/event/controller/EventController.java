package com.amanefer.catalog.core.event.controller;

import com.amanefer.catalog.api.event.dto.EventResponse;
import com.amanefer.catalog.api.event.dto.PaymentResponse;
import com.amanefer.catalog.api.event.dto.SeatHoldResponse;
import com.amanefer.catalog.api.event.dto.UserDataRequest;
import com.amanefer.catalog.core.event.service.EventService;
import com.amanefer.catalog.api.seat.dto.SeatResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/events")
@RequiredArgsConstructor
public class EventController {

    private final EventService eventService;

    @GetMapping
    public List<EventResponse> getAllEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{eventId}/seats")
    public List<SeatResponse> getEventSeats(@PathVariable("eventId") UUID eventId) {
        return eventService.getSeatByEventId(eventId);
    }

    @PostMapping("/{eventId}/seats/{seatId}/hold")
    public ResponseEntity<SeatHoldResponse> reserveSeat(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId,
            @RequestBody UserDataRequest userData
    ) {
        boolean isHold = eventService.reserveSeat(eventId, seatId, userData);

        return isHold
                ? ResponseEntity.ok().body(new SeatHoldResponse(true))
                : ResponseEntity.status(HttpStatus.CONFLICT).body(new SeatHoldResponse(false));
    }

    @PostMapping("/{eventId}/seats/{seatId}/pay")
    public PaymentResponse pay(
            @PathVariable("eventId") UUID eventId,
            @PathVariable("seatId") Long seatId,
            @RequestBody UserDataRequest userData
    ) {
        return eventService.pay(eventId, seatId, userData);
    }
}