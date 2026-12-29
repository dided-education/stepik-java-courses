package oop.module01.theme06.step05;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        for (int i = 1; i <= n; i++) {
            if (isArmstrongNumber(i)) {
                System.out.print(i + " ");
            }
        }
    }

    private static boolean isArmstrongNumber(int number) {
        int k = 0;
        int n = number;
        int countOfDigits = countOfDigits(n);

        while (n > 0) {
            k += (int) Math.pow(n % 10, countOfDigits);
            n /= 10;

            if (k > number) {
                return false;
            }
        }

        return k == number;
    }

    private static int countOfDigits(int n) {
        if (n == 0) {
            return 1;
        }

        int counter = 0;
        while (n > 0) {
            n /= 10;
            counter++;
        }

        return counter;
    }
}
