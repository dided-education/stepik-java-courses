package oop.module01.theme03.step15;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println(Math.round(Math.sqrt(a * a + b * b)));
    }
}
