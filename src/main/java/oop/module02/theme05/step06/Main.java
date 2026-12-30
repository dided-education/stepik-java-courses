package oop.module02.theme05.step06;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    static void identify(Object o) {
        if (o.getClass() == String.class) {
            System.out.println("String");
        } else if (o.getClass() == Integer.class) {
            System.out.println("Integer");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        if (scanner.hasNextInt()) {
            identify(scanner.nextInt());
        } else {
            identify(scanner.next());
        }
    }
}
