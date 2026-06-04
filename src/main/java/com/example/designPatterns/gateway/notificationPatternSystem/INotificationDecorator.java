package com.example.designPatterns.gateway.notificationPatternSystem;

abstract class INotificationDecorator implements INotification {

    protected INotification notification;

    public INotificationDecorator(INotification n) {
        this.notification = n;
    }
}
