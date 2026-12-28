package oop.module01.theme03.step08;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);
        int radius = scanner.nextInt();

        System.out.println((int) (Math.PI * radius * radius));

    }
}
