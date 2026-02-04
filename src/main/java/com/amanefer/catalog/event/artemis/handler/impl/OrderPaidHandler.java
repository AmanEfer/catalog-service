package com.amanefer.catalog.event.artemis.handler.impl;

import com.amanefer.catalog.event.artemis.handler.EventHandler;
import com.amanefer.catalog.event.dto.jms.OrderPaidEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderPaidHandler implements EventHandler<OrderPaidEvent> {

    @Override
    public Class<OrderPaidEvent> getSupportedType() {
        return OrderPaidEvent.class;
    }

    @Override
    public void handle(OrderPaidEvent event) {

        log.info("Handled OrderPaidEvent: orderId={}, eventId={}, seatId={}",
                event.orderId(), event.eventId(), event.seatId());
    }
}
