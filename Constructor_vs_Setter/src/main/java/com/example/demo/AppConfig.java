package com.example.demo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public PaymentGateway paymentGateway() {
        return new PaymentGateway();
    }

    @Bean
    public NotificationService notificationService() {
        return new NotificationService();
    }

    @Bean
    public PaymentService paymentService() {
        PaymentService service =
                new PaymentService(paymentGateway()); // constructor injection

        service.setNotificationService(notificationService()); // setter injection
        return service;
    }
}
