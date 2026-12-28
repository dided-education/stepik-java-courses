package oop.module01.theme05.step15;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int max = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;

        while (true) {
            int value = scanner.nextInt();

            if (value == 0) {
                break;
            }

            if (value > max) {
                max2 = max;
                max = value;
            } else if (value > max2 && value != max) {
                max2 = value;
            }
        }

        System.out.println(max2);
    }
}
