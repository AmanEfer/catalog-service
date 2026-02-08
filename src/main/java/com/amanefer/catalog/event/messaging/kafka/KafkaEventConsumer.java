package com.amanefer.catalog.event.messaging.kafka;

import com.amanefer.catalog.event.dto.messaging.EnvelopeEvent;
import com.amanefer.catalog.event.messaging.EventDispatcher;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;

@Slf4j
@RequiredArgsConstructor
public class KafkaEventConsumer {

    private final EventDispatcher dispatcher;

    @KafkaListener(
            topics = "${messaging.topic}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void listen(EnvelopeEvent envelope) {
        log.info("Received event with: type={}", envelope.eventType());

        dispatcher.dispatch(envelope.payload());
    }
}