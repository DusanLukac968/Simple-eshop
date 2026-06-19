package com.simple_eshop;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories
public class SimpleEshopApplication {
    public static void main(String[] args) {
        SpringApplication.run(SimpleEshopApplication.class, args);
    }
}
