package com.example.notificationlab;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;
import org.springframework.context.annotation.Primary;

@Component
@Primary
public class Email implements NotificationSender {

    public Email() {
        System.out.println("Email Constructor");
    }

    public void send() {
        System.out.println("Sending Email");
    }

    @PostConstruct
    public void start() {
        System.out.println("Email Bean Created");
    }

    @PreDestroy
    public void stop() {
        System.out.println("Email Bean Destroyed");
    }
}
