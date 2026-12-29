package oop.module01.theme07.step15;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        for (int i = 0; i < n / 2; ++i) {
            if (array[i] != array[n - 1 - i]) {
                System.out.println("NO");
                return;
            }
        }

        System.out.println("YES");
    }
}
