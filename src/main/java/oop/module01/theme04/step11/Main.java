package oop.module01.theme04.step11;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int value = scanner.nextInt();
        int maxValue = value;

        if (value != 0) {
            while (true) {
                value = scanner.nextInt();
                if (value == 0) {
                    break;
                }
                maxValue = Math.max(value, maxValue);
            }
        }

        System.out.println(maxValue);
    }
}
