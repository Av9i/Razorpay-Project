package com.example.RazorPay1.Configuration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration

public class config {
    @Value("${razorpay.key-id}")
    private String keyId;
    @Value("${razorpay.key-secret}")
    private String keySecret;
    @Bean
    public WebClient razorPay(WebClient.Builder builder)
    {
        return builder.baseUrl("https://api.razorpay.com/v1")
                .defaultHeaders(headers->headers.setBasicAuth(keyId, keySecret))
                .build();
    }
}
