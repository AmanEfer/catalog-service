package com.amanefer.catalog.event.config;

import com.amanefer.catalog.event.dto.OrderPaidEvent;
import com.amanefer.catalog.exception.CatalogJmsErrorHandler;
import jakarta.jms.ConnectionFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jms.annotation.EnableJms;
import org.springframework.jms.config.DefaultJmsListenerContainerFactory;
import org.springframework.jms.support.converter.JacksonJsonMessageConverter;
import org.springframework.jms.support.converter.MessageConverter;
import org.springframework.jms.support.converter.MessageType;
import org.springframework.util.ErrorHandler;

import java.util.Map;

@Slf4j
@Configuration
@EnableJms
public class JmsConfig {

    @Bean
    public MessageConverter messageConverter() {
        var converter = new JacksonJsonMessageConverter();
        converter.setTargetType(MessageType.TEXT);
        converter.setTypeIdPropertyName("_type");
        converter.setTypeIdMappings(
                Map.of(
                        OrderPaidEvent.class.getSimpleName(),
                        OrderPaidEvent.class
                )
        );

        return converter;
    }

    @Bean
    public DefaultJmsListenerContainerFactory jmsListenerContainerFactory(
            @Qualifier("jmsConnectionFactory") ConnectionFactory connectionFactory,
            MessageConverter messageConverter,
            ErrorHandler errorHandler
    ) {
        var factory = new DefaultJmsListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(messageConverter);
        factory.setPubSubDomain(true);
        factory.setErrorHandler(errorHandler);

        return factory;
    }

    @Bean
    public ErrorHandler errorHandler() {
        return new CatalogJmsErrorHandler();
    }
}
