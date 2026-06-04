package com.example.designPatterns.gateway.Strategy;

public class NoWalk implements WalkableRobot{


    @Override
    public void walk() {
        System.out.println("Cannot walk.");
    }
}
