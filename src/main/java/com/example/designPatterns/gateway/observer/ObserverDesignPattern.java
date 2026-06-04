package com.example.designPatterns.gateway.observer;

public class ObserverDesignPattern {

    public static void main(String[] args) {

        Channel channel = new Channel("CoderArmy");

        Subscriber subscriber = new Subscriber("Tarun",channel);
        Subscriber subscriber1 = new Subscriber("Varun",channel);

        channel.subscribe(subscriber);
        channel.subscribe(subscriber1);

        channel.uploadVideo("My first video");

        channel.unsubscribe(subscriber);

        channel.uploadVideo("My Second video");

    }
}
