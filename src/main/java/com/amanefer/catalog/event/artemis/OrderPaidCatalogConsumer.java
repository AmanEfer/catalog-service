package com.amanefer.catalog.event.artemis;

import com.amanefer.catalog.event.artemis.handler.EventHandler;
import com.amanefer.catalog.event.dto.jms.BaseEvent;
import com.amanefer.catalog.event.dto.jms.EnvelopeEvent;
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
    public void listen(EnvelopeEvent<? extends BaseEvent> envelope) {


        handlers.stream()
                .filter(handler -> handler.isSupported(envelope.payload()))
                .findFirst()
                .ifPresent(handler -> handler.handle(envelope.payload()));
    }
}
