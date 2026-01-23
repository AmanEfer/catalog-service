package com.amanefer.catalog.api.event.external.config;

import com.amanefer.catalog.api.event.external.client.booking.impl.BookingFeignClient;
import com.amanefer.catalog.api.event.external.client.booking.impl.BookingRestClient;
import com.amanefer.catalog.api.event.external.config.props.ClientProperties;
import com.amanefer.catalog.api.event.external.client.payment.impl.PaymentFeignClient;
import com.amanefer.catalog.api.event.external.client.payment.impl.PaymentRestClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Slf4j
@Configuration
@EnableConfigurationProperties(ClientProperties.class)
@EnableFeignClients(basePackages = "com.amanefer.catalog.api.event.external.client")
@RequiredArgsConstructor
public class ClientConfig {

    private final ClientProperties properties;

    @Bean
    @ConditionalOnProperty(
            prefix = "clients",
            name = "implementation",
            havingValue = "rest",
            matchIfMissing = true
    )
    public BookingRestClient bookingRestClient() {
        log.info("created bookingRestClient bean");

        return buildRestClient(
                properties.bookingService().baseUrl(),
                BookingRestClient.class
        );
    }

    @Bean
    @ConditionalOnProperty(
            prefix = "clients",
            name = "implementation",
            havingValue = "feign"
    )
    public BookingFeignClient bookingFeignClient(BookingFeignClient client) {
        log.info("created bookingFeignClient bean");

        return client;
    }

    @Bean
    @ConditionalOnProperty(
            prefix = "clients",
            name = "implementation",
            havingValue = "rest",
            matchIfMissing = true
    )
    public PaymentRestClient paymentRestClient() {
        log.info("created paymentRestClient bean");

        return buildRestClient(
                properties.paymentService().baseUrl(),
                PaymentRestClient.class
        );
    }

    @Bean
    @ConditionalOnProperty(
            prefix = "clients",
            name = "implementation",
            havingValue = "feign"
    )
    public PaymentFeignClient paymentFeignClient(PaymentFeignClient client) {
        log.info("created paymentFeignClient bean");

        return client;
    }

    private <T> T buildRestClient(String url, Class<T> clientClass) {
        var restClient = RestClient.builder()
                .baseUrl(url)
                .build();

        var factory = HttpServiceProxyFactory.builder()
                .exchangeAdapter(RestClientAdapter.create(restClient))
                .build();

        return factory.createClient(clientClass);
    }
}