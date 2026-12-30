package oop.module02.theme03.step07;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Product product = new Product();
        product.setName(scanner.nextLine().trim());

        System.out.println(product.getName());
    }
}

class Product {
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String n) {
        if (n == null || n.isEmpty() || n.equals("null")) {
            name = "Unknown";
        } else {
            name = n;
        }
    }
}