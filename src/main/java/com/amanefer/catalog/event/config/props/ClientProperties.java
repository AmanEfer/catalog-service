package com.amanefer.catalog.event.config.props;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "clients")
public record ClientProperties(
        TicketService bookingService,
        TicketService paymentService
) {
    public record TicketService(
            String baseUrl
    ) {
    }
}
