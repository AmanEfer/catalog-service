package com.amanefer.catalog.event.service;

import com.amanefer.catalog.event.dto.EventResponse;
import com.amanefer.catalog.event.external.booking.BookingHttpClient;
import com.amanefer.catalog.event.mapper.EventMapper;
import com.amanefer.catalog.event.repository.EventRepository;
import com.amanefer.catalog.seat.dto.SeatResponse;
import com.amanefer.catalog.seat.service.SeatService;
import com.amanefer.common.booking.SeatHoldRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final EventMapper eventMapper;
    private final SeatService seatService;
    private final BookingHttpClient bookingHttpClient;

    @Transactional(readOnly = true)
        public List<EventResponse> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(eventMapper::toResponse)
                .toList();
    }
    @Transactional(readOnly = true)
    public List<SeatResponse> getSeatByEventId(UUID eventId) {
        return seatService.getSeatsByEventId(eventId);
    }


    @Transactional
    public boolean reserveSeat(UUID eventId, Long seatId, SeatHoldRequest request) {
        return bookingHttpClient.holdSeat(eventId, seatId, request);
    }
}
