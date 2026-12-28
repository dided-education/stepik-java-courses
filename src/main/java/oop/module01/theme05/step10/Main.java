package oop.module01.theme05.step10;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.println("#".repeat(i));
        }
    }
}
