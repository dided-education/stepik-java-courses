package oop.module01.theme06.step04;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        long maxCountOfSteps = 0;
        long maxValue = 0;

        int[] cache = new int[n + 1];

        for (long i = 1; i <= n; i++) {
            long countOfSteps = countOfSteps(i, cache);
            if (countOfSteps > maxCountOfSteps) {
                maxCountOfSteps = countOfSteps;
                maxValue = i;
            }
        }

        System.out.println(maxValue);
    }

    private static int countOfSteps(long n, int[] cache) {
        int counter = 0;
        long x = n;

        while (x != 1) {
            if (x <= n && cache[(int) x] != 0) {
                counter += cache[(int) x];
                break;
            }
            if (x % 2 == 0) {
                x /= 2;
            } else {
                x = x * 3 + 1;
            }
            counter++;
        }

        cache[(int) n] = counter;
        return counter;
    }
}
