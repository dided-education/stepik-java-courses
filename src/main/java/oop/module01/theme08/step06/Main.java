package oop.module01.theme08.step06;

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

        int x = scanner.nextInt();
        for (int i = n - 1; i >= 0; i--) {
            if (array[i] == x) {
                System.out.println(i);
                return;
            }
        }
        System.out.println(-1);
    }
}
