package com.example.designPatterns.gateway.Strategy;

public class NoTalk implements TalkableRobot{


    @Override
    public void talk() {
        System.out.println("Cannot talk.");
    }
}
