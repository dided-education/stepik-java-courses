package oop.module01.theme05.step13;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        double s = scanner.nextDouble();
        int p = scanner.nextInt();
        int y = scanner.nextInt();

        for (int i = 0; i < y; ++i) {
            s = s + s * p / 100;
        }

        System.out.println((int) s);
    }
}
