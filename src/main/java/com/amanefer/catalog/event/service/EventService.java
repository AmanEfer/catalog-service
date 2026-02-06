package com.amanefer.catalog.event.service;

import com.amanefer.catalog.event.clients.booking.BookingClient;
import com.amanefer.catalog.event.clients.payment.PaymentClient;
import com.amanefer.catalog.event.dto.EventResponse;
import com.amanefer.catalog.event.dto.PaymentResponse;
import com.amanefer.catalog.event.dto.SeatSelectionRequest;
import com.amanefer.catalog.event.dto.UserDataRequest;
import com.amanefer.catalog.event.mapper.EventMapper;
import com.amanefer.catalog.event.repository.EventRepository;
import com.amanefer.catalog.exception.SeatHoldingException;
import com.amanefer.catalog.exception.SeatNotFoundException;
import com.amanefer.catalog.exception.SeatSoldException;
import com.amanefer.catalog.seat.dto.SeatResponse;
import com.amanefer.catalog.seat.model.SeatStatus;
import com.amanefer.catalog.seat.repository.SeatRepository;
import com.amanefer.catalog.seat.service.SeatService;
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
    private final SeatRepository seatRepository;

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
    public PaymentResponse processSeatPayment(SeatSelectionRequest request) {

        var seatHold = bookingClient.getSeatHold(request.eventId(), request.seatId())
                .orElseThrow(() ->
                        new SeatHoldingException("Seat with ID %d wasn't hold".formatted(request.seatId())));

        if (!seatHold.userId().equals(request.userId())) {
            throw new SeatHoldingException("Seat with ID %s was held by another user".formatted(request.userId()));
        }

        var seat = seatRepository.findById(request.seatId())
                .orElseThrow(() ->
                        new SeatNotFoundException("Seat %d wasn't found".formatted(request.seatId())));

        if (seat.getStatus() == SeatStatus.SOLD) {
            throw new SeatSoldException("Seat %d is already sold".formatted(request.seatId()));
        }

        return paymentClient.pay(request);
    }
}
