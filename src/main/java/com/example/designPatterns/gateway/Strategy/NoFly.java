package com.example.designPatterns.gateway.Strategy;

public class NoFly implements FlyableRobot {


    @Override
    public void fly() {
        System.out.println("Cannot fly.");
    }
}
