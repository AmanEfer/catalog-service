package com.amanefer.catalog.event.artemis.handler.impl;

import com.amanefer.catalog.event.artemis.handler.EventHandler;
import com.amanefer.catalog.event.dto.jms.BaseEvent;
import com.amanefer.catalog.event.dto.jms.OrderPaidEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderPaidConsumer implements EventHandler {

    @Override
    public boolean isSupported(BaseEvent event) {
        return event instanceof OrderPaidEvent;
    }

    @Override
    public void handle(BaseEvent event) {
        var orderPaidEvent = (OrderPaidEvent) event;

        log.info("Handled Order Paid Event: orderId={}, eventId={}, seatId={}",
                orderPaidEvent.orderId(), orderPaidEvent.eventId(), orderPaidEvent.seatId());
    }
}
