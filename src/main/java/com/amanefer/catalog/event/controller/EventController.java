package com.amanefer.catalog.event.controller;

import com.amanefer.catalog.event.dto.EventResponse;
import com.amanefer.catalog.event.service.EventService;
import com.amanefer.catalog.seat.dto.SeatResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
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
}
