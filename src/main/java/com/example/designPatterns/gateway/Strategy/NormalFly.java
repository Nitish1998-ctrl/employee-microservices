package com.example.designPatterns.gateway.Strategy;

public class NormalFly implements FlyableRobot{


    @Override
    public void fly() {
        System.out.println("Flying normally...");
    }
}
