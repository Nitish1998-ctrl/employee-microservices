package com.example.designPatterns.gateway.googleDocs;

public class NewLineElement implements DocumentElement{

    @Override
    public String render() {
        return "\n";
    }
}
