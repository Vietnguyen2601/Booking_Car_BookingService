package com.example.booking.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.SimpleAsyncTaskScheduler;

@Configuration
public class ApplicationConfig {
    @Bean
    public SimpleAsyncTaskScheduler taskScheduler() {
        return new SimpleAsyncTaskScheduler();
    }
}
