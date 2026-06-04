package com.example.designPatterns.gateway.notificationPatternSystem;

public class PopUpStrategy implements INotificationStrategy{

    @Override
    public void sendNotification(String content) {
        System.out.println("Sending Popup Notification: \n" + content);
    }
}
