package com.example.designPatterns.gateway.notificationPatternSystem;

public class TimestampDecorator extends INotificationDecorator{

    public TimestampDecorator(INotification n) {
        super(n);
    }


    @Override
    public String getContent() {
        return "[2025-04-13 14:22:00] " + notification.getContent();
    }
}
