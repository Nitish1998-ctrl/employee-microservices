package com.example.designPatterns.gateway.decorater;

public class HeightUp extends DecoratorCharacter{

    public HeightUp(Character c) {
        super(c);
    }


    @Override
    public String getAbilities() {
        return character.getAbilities()+ " with HeightUp";
    }
}
