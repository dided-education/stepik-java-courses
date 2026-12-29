    package oop.module01.theme08.step08;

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

        int counter = 0;
        for (int i = 1; i < n - 1; i++) {
            if (array[i - 1] < array[i] && array[i] > array[i + 1]) {
                counter++;
            }
        }
        System.out.println(counter);
    }
}
