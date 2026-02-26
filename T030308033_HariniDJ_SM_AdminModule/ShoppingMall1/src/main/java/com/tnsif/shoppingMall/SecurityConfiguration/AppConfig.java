package com.tnsif.shoppingMall.SecurityConfiguration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

@Configuration 
public class AppConfig {

    /**
     * RestTemplate is a synchronous client to perform HTTP requests.
     * We define it as a @Bean here so we can @Autowire it anywhere in the app
     * to call external APIs (like a payment gateway or weather API).
     */
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }

    /**
     * Example of a custom String bean.
     * This is useful for global constants used across multiple layers.
     */
    @Bean
    public String mallName() {
        return "Nexus Select City Mall";
    }
}