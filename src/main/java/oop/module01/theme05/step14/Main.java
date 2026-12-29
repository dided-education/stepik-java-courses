package oop.module01.theme05.step14;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        int counter = 0;

        if (n == 0) {
            counter = 1;
        } else if (n < 0) {
            n *= -1;
        }

        while (n > 0) {
            if ((n % 10) % 2 == 0) {
                counter++;
            }
            n /= 10;
        }

        System.out.println(counter);
    }
}
