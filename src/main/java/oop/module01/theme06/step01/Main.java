package oop.module01.theme06.step01;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        int prime = 2;
        while (n > 1) {
            if (n % prime == 0) {
                n /= prime;
                System.out.print(prime + " ");
            } else {
                prime = nextPrime(prime);
            }
        }
    }

    private static int nextPrime(int number) {
        while (true) {
            number++;
            if (isPrime(number)) {
                return number;
            }
        }
    }

    private static boolean isPrime(int number) {
        if (number == 1) {
            return false;
        }

        for (int i = 2; i <= Math.sqrt(number); ++i) {
            if (number % i == 0) {
                return false;
            }
        }

        return true;
    }
}
