package com.amanefer.catalog.event.config;

import com.amanefer.catalog.event.config.props.MessagingProperties;
import com.amanefer.catalog.event.messaging.EventDispatcher;
import com.amanefer.catalog.event.messaging.artemis.JmsEventConsumer;
import com.amanefer.catalog.event.messaging.kafka.KafkaEventConsumer;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Slf4j
@Configuration
@RequiredArgsConstructor
@EnableConfigurationProperties(MessagingProperties.class)
public class MessagingConfig {

    private final EventDispatcher dispatcher;

    @Bean
    @ConditionalOnProperty(
            prefix = "messaging",
            name = "broker",
            havingValue = "artemis"
    )
    public JmsEventConsumer jmsEventConsumer() {
        log.info("Created jmsEventConsumer bean. Using Artemis");

        return new JmsEventConsumer(dispatcher);
    }

    @Bean
    @ConditionalOnProperty(
            prefix = "messaging",
            name = "broker",
            havingValue = "kafka"
    )
    public KafkaEventConsumer kafkaEventConsumer() {
        log.info("Created kafkaEventConsumer bean. Using Kafka");

        return new KafkaEventConsumer(dispatcher);
    }
}
