package oop.module01.theme06.step02;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();

        for (int a = 1; a < n; ++a) {
            int b = sumOfDividers(a);
            if (b > a && b < n && sumOfDividers(b) == a) {
                System.out.println(a + " " + b);
            }
        }
    }

    private static int sumOfDividers(int number) {
        if (number < 2) return 0;
        int sum = 1;
        for (int i = 2; i * i <= number; ++i) {
            if (number % i == 0) {
                sum += i;
                if (i != number / i) sum += number / i;
            }
        }
        return sum;
    }
}
