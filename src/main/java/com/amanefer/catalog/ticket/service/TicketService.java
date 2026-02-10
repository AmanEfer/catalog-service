package com.amanefer.catalog.ticket.service;

import com.amanefer.catalog.event.dto.messaging.OrderPaidEvent;
import com.amanefer.catalog.event.repository.EventRepository;
import com.amanefer.catalog.exception.EventNotFoundException;
import com.amanefer.catalog.exception.SeatNotFoundException;
import com.amanefer.catalog.exception.TicketPaidException;
import com.amanefer.catalog.exception.TicketProcessingException;
import com.amanefer.catalog.seat.repository.SeatRepository;
import com.amanefer.catalog.ticket.model.Ticket;
import com.amanefer.catalog.ticket.repository.TicketRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Slf4j
@Service
@RequiredArgsConstructor
public class TicketService {

    private final TicketRepository ticketRepository;
    private final EventRepository eventRepository;
    private final SeatRepository seatRepository;

    @Transactional
    public void createTicket(OrderPaidEvent orderPaidEvent) {
        if (ticketRepository.existsByOrderId(orderPaidEvent.orderId())) {
            throw new TicketProcessingException("Ticket with ID %s already was processed"
                    .formatted(orderPaidEvent.orderId()));
        }

        if (ticketRepository.existsByEventIdAndSeatId(orderPaidEvent.eventId(), orderPaidEvent.seatId())) {
            throw new TicketPaidException("Ticket was already paid");
        }

        var event = eventRepository.findById(orderPaidEvent.eventId())
                .orElseThrow(() ->
                        new EventNotFoundException("Event with ID %s not found"
                                .formatted(orderPaidEvent.eventId())));

        var seat = seatRepository.findById(orderPaidEvent.seatId())
                .orElseThrow(() ->
                        new SeatNotFoundException("Seat with ID %s not found"
                                .formatted(orderPaidEvent.seatId())));

        seat.markAsSold();

        var ticket = new Ticket(event, seat, orderPaidEvent.orderId());

        ticketRepository.save(ticket);

        log.info("Ticket has been created: orderId={}, eventId={}, seatId={}",
                orderPaidEvent.orderId(), ticket.getId(), seat.getId());
    }
}
