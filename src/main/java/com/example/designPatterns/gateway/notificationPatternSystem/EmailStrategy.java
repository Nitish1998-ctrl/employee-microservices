package com.example.designPatterns.gateway.notificationPatternSystem;


public class EmailStrategy implements  INotificationStrategy{

    private String emailId;

    public EmailStrategy(String emailId) {
        this.emailId = emailId;
    }

    @Override
    public void sendNotification(String content) {

        System.out.println("Sending email Notification to: " + emailId + "\n" + content);
    }
}
