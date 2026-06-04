package com.example.designPatterns.gateway.decorater;

abstract class DecoratorCharacter implements Character {

    protected Character character;

    public DecoratorCharacter(Character c) {
        this.character = c;
    }
}
