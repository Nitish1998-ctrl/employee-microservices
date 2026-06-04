package com.example.designPatterns.gateway.Strategy;

public class NormalWalk implements WalkableRobot{


    @Override
    public void walk() {
        System.out.println("Walking normally...");

    }
}
