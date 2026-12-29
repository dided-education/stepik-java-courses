package oop.module01.theme03.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        long n = scanner.nextLong();
        System.out.println((n + 128) % 256 - 128);
    }
}
