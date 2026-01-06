package com.vzw.cart_service.config;





import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    // 🔹 EXPLICITLY define Builder
    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    // 🔹 Use Builder to create RestClient
    @Bean
    public RestClient restClient(RestClient.Builder builder) {
        return builder.build();
    }
}
