package com.example.designPatterns.gateway.googleDocs;

public class DatabaseStorage implements Persistence{


    @Override
    public void save(String data) {
        System.out.println(data+ "is saved in DB");
    }
}
