package oop.module01.theme03.step11;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();

        System.out.println((long) n * 24 * 60 * 60 * 1000);
    }
}
