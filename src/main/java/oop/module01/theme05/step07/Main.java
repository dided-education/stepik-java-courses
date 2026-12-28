package oop.module01.theme05.step07;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();

        for (int i = 3; i <= n; i += 3) {
            if (i % 5 == 0) {
                continue;
            }
            System.out.print(i + " ");
        }
    }
}
