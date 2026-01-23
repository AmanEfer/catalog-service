package com.amanefer.catalog.core.event.service;

import com.amanefer.catalog.api.event.external.client.booking.BookingClient;
import com.amanefer.catalog.api.event.dto.EventResponse;
import com.amanefer.catalog.api.event.dto.PaymentResponse;
import com.amanefer.catalog.api.event.dto.SeatSelectionRequest;
import com.amanefer.catalog.api.event.dto.UserDataRequest;
import com.amanefer.catalog.api.event.external.client.payment.PaymentClient;
import com.amanefer.catalog.core.event.mapper.EventMapper;
import com.amanefer.catalog.core.event.repository.EventRepository;
import com.amanefer.catalog.api.seat.dto.SeatResponse;
import com.amanefer.catalog.core.seat.service.SeatService;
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
    private final BookingClient bookingClient;
    private final PaymentClient paymentClient;

    public List<EventResponse> getAllEvents() {
        return eventRepository.findAll().stream()
                .map(eventMapper::toResponse)
                .toList();
    }

    public List<SeatResponse> getSeatByEventId(UUID eventId) {
        return seatService.getSeatsByEventId(eventId);
    }


    @Transactional
    public boolean reserveSeat(UUID eventId, Long seatId, UserDataRequest userData) {
        var request = SeatSelectionRequest.builder()
                .eventId(eventId)
                .seatId(seatId)
                .userId(userData.userId())
                .build();

        return bookingClient.holdSeat(request);
    }

    @Transactional
    public PaymentResponse pay(UUID eventId, Long seatId, UserDataRequest userData) {
        var request = SeatSelectionRequest.builder()
                .eventId(eventId)
                .userId(userData.userId())
                .seatId(seatId)
                .build();

        return paymentClient.pay(request);
    }
}
