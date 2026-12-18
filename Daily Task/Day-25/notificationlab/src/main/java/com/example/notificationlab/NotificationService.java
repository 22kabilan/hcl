package com.example.notificationlab;

import org.springframework.stereotype.Component;
import org.springframework.beans.factory.annotation.Qualifier;

@Component
public class NotificationService {

    NotificationSender sender;

    public NotificationService(@Qualifier("SMS") NotificationSender sender) {
        this.sender = sender;
    }

    public void notifyUser() {
        sender.send();
    }
}