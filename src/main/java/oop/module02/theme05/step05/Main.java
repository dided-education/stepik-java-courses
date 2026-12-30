package oop.module02.theme05.step05;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Item item = new Item(scanner.next(), scanner.nextDouble());

        System.out.println(item);
    }
}

class Item {
    private String name;
    private double price;

    public Item(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        if (price > 1000) {
            return name.toUpperCase() + " - Expensive";
        }
        return name + " - Cheap";
    }
}