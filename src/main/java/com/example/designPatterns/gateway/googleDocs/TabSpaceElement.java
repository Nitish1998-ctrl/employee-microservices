package com.example.designPatterns.gateway.googleDocs;

public class TabSpaceElement implements DocumentElement{


    @Override
    public String render() {
        return "\t";
    }
}
