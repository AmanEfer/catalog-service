package com.amanefer.catalog.event.external.config;

import com.amanefer.catalog.event.external.booking.BookingHttpClient;
import com.amanefer.catalog.event.external.payment.PaymentHttpClient;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

@Configuration
public class HttpClientConfig {

    @Value("${booking-service.base-url}")
    private String bookingBaseUrl;

    @Value("${payment-service.base-url}")
    private String paymentBaseUrl;

    @Bean
    public BookingHttpClient bookingHttpClient() {
        return buildHttpServiceProxyFactory(bookingBaseUrl)
                .createClient(BookingHttpClient.class);
    }

    @Bean
    public PaymentHttpClient paymentHttpClient() {
        return buildHttpServiceProxyFactory(paymentBaseUrl)
                .createClient(PaymentHttpClient.class);
    }

    private HttpServiceProxyFactory buildHttpServiceProxyFactory(String url) {
        var restClient = RestClient.builder()
                .baseUrl(url)
                .build();

        return HttpServiceProxyFactory.builder()
                .exchangeAdapter(RestClientAdapter.create(restClient))
                .build();
    }
}