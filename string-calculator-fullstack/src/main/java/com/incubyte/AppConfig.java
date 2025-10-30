package com.incubyte;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public StringCalculatorService stringCalculatorService() {
        return new StringCalculatorService();
    }
}