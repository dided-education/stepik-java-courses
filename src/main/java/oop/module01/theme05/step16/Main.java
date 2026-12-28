package oop.module01.theme05.step16;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();

        int sum1 = 0;
        for (int i = 0; i < 3; i++) {
            sum1 += n % 10;
            n /= 10;
        }

        int sum2 = 0;
        for (int i = 0; i < 3; i++) {
            sum2 += n % 10;
            n /= 10;
        }

        System.out.println(sum1 == sum2 ? "YES" : "NO");
    }
}
