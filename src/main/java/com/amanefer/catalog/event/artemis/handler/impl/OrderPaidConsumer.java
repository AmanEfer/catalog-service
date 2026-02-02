package com.amanefer.catalog.event.artemis.handler.impl;

import com.amanefer.catalog.event.artemis.JmsEventMapper;
import com.amanefer.catalog.event.artemis.dto.EventType;
import com.amanefer.catalog.event.artemis.handler.EventHandler;
import com.amanefer.catalog.event.dto.OrderPaidEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderPaidConsumer implements EventHandler {

    private final JmsEventMapper mapper;

    @Override
    public boolean isSupported(String eventType) {
        return EventType.ORDER_PAID.name().equals(eventType);
    }

    @Override
    public void handle(Object event) {
        var orderPaidEvent = mapper.map(event, OrderPaidEvent.class);

        log.info("Handles OrderPaidEvent: orderId={}, eventId={}, seatId={}",
                orderPaidEvent.orderId(), orderPaidEvent.eventId(),  orderPaidEvent.seatId());
    }
}
