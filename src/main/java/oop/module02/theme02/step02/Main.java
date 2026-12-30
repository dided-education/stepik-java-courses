package oop.module02.theme02.step02;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Greeter greeter = new Greeter();
        greeter.sayHello();
    }
}

class Greeter {
    public void sayHello() {
        System.out.println("Hello!");
    }
}