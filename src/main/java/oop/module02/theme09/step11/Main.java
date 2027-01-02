package oop.module02.theme09.step11;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int age = scanner.nextInt();
        try {
            checkAge(age);
            System.out.println("OK");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

    }

    private static void checkAge(int age) {
        if (age < 0 || age > 150) {
            throw new IllegalArgumentException("Invalid age");
        }
    }
}
