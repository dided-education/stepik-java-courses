package oop.module02.theme08.step02;

public class Main {
    public static void main(String[] args) {
        Movable car = new Car();
        car.move();
    }
}

interface Movable {
    void move();
}

class Car implements Movable {
    @Override
    public void move() {
        System.out.println("Car is moving");
    }
}
