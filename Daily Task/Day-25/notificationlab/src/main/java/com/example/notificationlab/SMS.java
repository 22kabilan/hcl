package com.example.notificationlab;

import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class SMS implements NotificationSender {

    public SMS() {
        System.out.println("SMS Constructor");
    }

    public void send() {
        System.out.println("Sending SMS");
    }
}
