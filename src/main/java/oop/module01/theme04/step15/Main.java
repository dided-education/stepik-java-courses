package oop.module01.theme04.step15;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("*".repeat(n));
        }
    }
}
