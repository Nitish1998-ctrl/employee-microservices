package com.example.designPatterns.gateway.notificationPatternSystem;

public class SignatureDecorator extends INotificationDecorator{

    private String signature;

    public SignatureDecorator(INotification n, String sig) {
        super(n);
        this.signature = sig;
    }

    @Override
    public String getContent() {
        return notification.getContent() + "\n-- " + signature + "\n\n";
    }
}
