package oop.module02.theme08.step04;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Calculator calculator = new Adder();
        System.out.println(calculator.compute(scanner.nextInt(), scanner.nextInt()));
    }
}

interface Calculator {
    int compute(int a, int b);
}

class Adder implements Calculator {
    @Override
    public int compute(int a, int b) {
        return a + b;
    }
}
