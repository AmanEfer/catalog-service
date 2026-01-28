package com.amanefer.catalog.event.artemis;

import com.amanefer.catalog.event.dto.OrderPaidEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderPaidCatalogConsumer {

    @JmsListener(
            destination = "${app.jms.order-paid-topic}",
            containerFactory = "jmsListenerContainerFactory"
    )
    public void listen(OrderPaidEvent orderPaidEvent) {
        log.info("OrderPaidEventConsumer.listen(): Recieved OrderPaidEvent: {}", orderPaidEvent);


    }
}
