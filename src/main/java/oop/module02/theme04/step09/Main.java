package oop.module02.theme04.step09;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Square square = new Square(scanner.nextDouble());
        Rectangle rectangle = new Rectangle(scanner.nextDouble(), scanner.nextDouble());

        System.out.println(square.getArea());
        System.out.println(rectangle.getArea());
    }
}

abstract class Figure {
    abstract double getArea();
}

class Square extends Figure {
    protected double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    double getArea() {
        return side * side;
    }
}

class Rectangle extends Figure {
    protected double a;
    protected double b;

    public Rectangle(double a, double b) {
        this.a = a;
        this.b = b;
    }

    @Override
    double getArea() {
        return a * b;
    }
}
