package oop.module02.theme08.step07;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Circle circle = new Circle(scanner.nextInt());
        System.out.println(circle.area());
    }
}

interface Constants {
    double PI = 3.14;
}

class Circle {
    private final int radius;

    Circle(int radius) {
        this.radius = radius;
    }

    double area() {
        return Constants.PI * radius * radius;
    }
}
