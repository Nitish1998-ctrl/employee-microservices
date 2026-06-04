package com.example.designPatterns.gateway.Strategy;

public class CompanionRobot extends Robot{

    public CompanionRobot(WalkableRobot w, TalkableRobot t, FlyableRobot f) {
        super(w, t, f);
    }

    @Override
    public void projection() {

        System.out.println("Displaying friendly companion features...");
    }
}
