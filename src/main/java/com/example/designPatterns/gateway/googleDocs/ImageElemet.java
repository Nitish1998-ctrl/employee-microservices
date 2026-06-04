package com.example.designPatterns.gateway.googleDocs;

public class ImageElemet implements DocumentElement{

    private String imagePath;

    public ImageElemet(String imagePath) {
        this.imagePath = imagePath;
    }


    @Override
    public String render() {
        return "[Image: " + imagePath + "]";
    }
}
