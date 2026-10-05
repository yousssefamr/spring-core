package com.example.springcore.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AnotherConfig {

    @Bean
    String helloWorld() {
        return "Hello World!";
    }

    @Bean
    Integer randomNumber() {
        return 22;
    }

}
