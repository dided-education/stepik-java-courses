package oop.module01.theme07.step13;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        int[] array = new int[n];
        int k = 1;

        for (int i = k; i < n; i++) {
            array[i] = scanner.nextInt();
        }
        for (int i = 0; i < k; ++i) {
            array[i] = scanner.nextInt();
        }

        for (int i = 0; i < n; i++) {
            System.out.print(array[i] + " ");
        }
    }
}
