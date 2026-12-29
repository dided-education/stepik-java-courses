package oop.module01.theme07.step14;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        int[] array = new int[n];
        array[0] = scanner.nextInt();
        int counter = 1;

        for (int i = 1; i < n; i++) {
            array[i] = scanner.nextInt();
            if (array[i - 1] != array[i]) {
                counter++;
            }
        }

        System.out.println(counter);
    }
}
