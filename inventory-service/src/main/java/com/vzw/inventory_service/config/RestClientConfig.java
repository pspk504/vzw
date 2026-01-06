package com.vzw.inventory_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {

    @Bean
    public RestClient.Builder restClientBuilder() {
        return RestClient.builder();
    }

    @Bean
    public RestClient catalogRestClient(
            RestClient.Builder builder,
            @Value("${catalog.service.base-url}") String baseUrl) {

        return builder
                .baseUrl(baseUrl)
                .build();
    }
    /*@Bean
public RestClient.Builder restClientBuilder() {
    return RestClient.builder()
            .requestFactory(
                HttpComponentsClientHttpRequestFactoryBuilder.create()
                    .setConnectTimeout(Duration.ofSeconds(3))
                    .setReadTimeout(Duration.ofSeconds(5))
                    .build()
            );
}
*/
}
