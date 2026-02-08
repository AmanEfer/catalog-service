package com.amanefer.catalog.event.messaging.handler.impl;

import com.amanefer.catalog.event.dto.messaging.OrderPaidEvent;
import com.amanefer.catalog.event.messaging.handler.EventHandler;
import com.amanefer.catalog.ticket.service.TicketService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderPaidHandler implements EventHandler<OrderPaidEvent> {

    private final TicketService ticketService;

    @Override
    public Class<OrderPaidEvent> getSupportedType() {
        return OrderPaidEvent.class;
    }

    @Override
    public void handle(OrderPaidEvent event) {
        log.info("Handled OrderPaidEvent: orderId={}, eventId={}, seatId={}",
                event.orderId(), event.eventId(), event.seatId());

        ticketService.createTicket(event);
    }
}
