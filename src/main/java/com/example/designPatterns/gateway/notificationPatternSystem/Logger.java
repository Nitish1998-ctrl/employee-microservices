package com.example.designPatterns.gateway.notificationPatternSystem;

public class Logger implements IObserver{

    private NotificationObservable notificationObservable;

    public Logger() {
        this.notificationObservable = NotificationService.getInstance().getObservable();
        notificationObservable.addObserver(this);
    }

    public Logger(NotificationObservable observable) {
        notificationObservable.addObserver(this);
        this.notificationObservable = observable;
    }

    @Override
    public void update() {
        System.out.println("Logging New Notification : \n" + notificationObservable.getNotificationContent());
    }

}
