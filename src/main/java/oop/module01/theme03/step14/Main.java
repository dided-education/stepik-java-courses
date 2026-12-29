package oop.module01.theme03.step14;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        long current = scanner.nextLong();
        long total = scanner.nextLong();

        System.out.println((current * 100) / total + "%");
    }
}
