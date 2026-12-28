package oop.module01.theme05.step08;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        int answer = 0;

        while (n > 0) {
            answer = answer * 10 + n % 10;
            n /= 10;
        }

        System.out.println(answer);
    }
}
