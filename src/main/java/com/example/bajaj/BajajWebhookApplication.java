package com.example.bajaj;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.bajaj.service.WebhookService;

@SpringBootApplication
public class BajajWebhookApplication {

    public static void main(String[] args) {
        SpringApplication.run(BajajWebhookApplication.class, args);
    }


    @Bean
    public CommandLineRunner runner(WebhookService webhookService) {
        return args -> {
            webhookService.executeFlow();

        };
    }
}
