package oop.module01.theme05.step02;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        long powA = 1;

        for (int i = 0; i < b; i++) {
            powA *= a;
        }

        System.out.println(powA);
    }
}
