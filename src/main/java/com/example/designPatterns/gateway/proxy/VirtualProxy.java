package com.example.designPatterns.gateway.proxy;

interface Image{
    void display();
}

class RealImage implements Image{
    private String filename;

    public RealImage(String file) {
        this.filename = file;
        System.out.println("[RealImage] Loading image from disk: " + filename);
    }

    @Override
    public void display() {
        System.out.println("[RealImage] Displaying " + filename);
    }
}

class ImageProxy implements Image {
    private RealImage realImage;
    private String filename;

    public ImageProxy(String file) {
        this.filename = file;
        this.realImage = null;
    }

    @Override
    public void display() {
        if (realImage == null) {
            realImage = new RealImage(filename);
        }
        realImage.display();
    }
}


public class VirtualProxy {

    public static void main(String[] args) {
        Image image1 = new ImageProxy("simple.jpg");
        image1.display();
    }
}
