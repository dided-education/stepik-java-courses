package oop.module02.theme02.step11;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Cat cat1 = new Cat(scanner.next());
        cat1.meow();

        Cat cat2 = new Cat(scanner.next());
        cat2.meow();
    }
}

class Cat {
    private String name;

    public Cat(String name) {
        this.name = name;
    }

    public void meow() {
        System.out.printf("%s говорит Мяу!\n", name);
    }
}