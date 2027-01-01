package oop.module02.theme08.step05;

public class Main {
    public static void main(String[] args) {
        SmartPhone phone = new SmartPhone();
        phone.takePhoto();
        phone.call();
    }
}

interface Camera {
    void takePhoto();
}

interface Phone {
    void call();
}

class SmartPhone implements Camera, Phone {
    @Override
    public void takePhoto() {
        System.out.println("Photo taken");
    }

    @Override
    public void call() {
        System.out.println("Calling...");
    }
}
