package com.amanefer.catalog.event.artemis;

import com.amanefer.catalog.event.artemis.dto.EnvelopeEvent;
import com.amanefer.catalog.event.artemis.handler.EventHandler;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

import java.util.Set;

@Slf4j
@Component
@RequiredArgsConstructor
public class OrderPaidCatalogConsumer {

    private final Set<EventHandler> handlers;

    @JmsListener(
            destination = "${app.jms.order-paid-topic}",
            containerFactory = "jmsListenerContainerFactory"
    )
    public void listen(EnvelopeEvent envelope) {
        log.info("Recieved envelope with type: type={}",
                envelope.type());

        handlers.stream()
                .filter(handler -> handler.isSupported(envelope.type()))
                .findFirst()
                .ifPresent(handler -> handler.handle(envelope.payload()));
    }
}
