package com.example.designPatterns.gateway.Strategy;

public class StrategyDesignPattern {

    public static void main(String[] args) {

        Robot robot = new CompanionRobot(new NormalWalk(), new NormalTalk(), new NoFly());
        robot.talk();
        robot.walk();
        robot.fly();
        robot.projection();

        Robot robot1 = new WorkerRobot(new NoWalk(), new NoTalk(), new NormalFly());
        robot1.talk();
        robot1.walk();
        robot1.fly();
        robot1.projection();
    }
}
