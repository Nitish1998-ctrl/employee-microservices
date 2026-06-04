package com.example.designPatterns.gateway;

import java.util.Random;

public class PaytmBankingSystem implements BankingSystem{

    private Random random = new Random();

    public PaytmBankingSystem() {}

    @Override
    public boolean processPayment(double amount) {

        int r = random.nextInt(100);
        return r < 80;
    }
}
