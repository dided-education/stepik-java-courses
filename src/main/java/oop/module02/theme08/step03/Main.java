package oop.module02.theme08.step03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Greeting greeting = scanner.nextInt() == 1 ? new English() : new Russian();
        greeting.sayHello();
    }
}

interface Greeting {
    void sayHello();
}

class English implements Greeting {
    @Override
    public void sayHello() {
        System.out.println("Hello");
    }
}

class Russian implements Greeting {
    @Override
    public void sayHello() {
        System.out.println("Привет");
    }
}
