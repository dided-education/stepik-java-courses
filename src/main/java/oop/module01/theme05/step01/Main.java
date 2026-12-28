package oop.module01.theme05.step01;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        long factorial = 1;

        for (int i = 1; i <= n; ++i) {
            factorial *= i;
        }

        System.out.println(factorial);
    }
}
