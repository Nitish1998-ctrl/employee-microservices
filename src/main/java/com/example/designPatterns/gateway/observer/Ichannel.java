package com.example.designPatterns.gateway.observer;

public interface Ichannel {

    void subscribe(ISubscriber subscriber);
    void unsubscribe(ISubscriber subscriber);
    void notifySubscribers();
}
