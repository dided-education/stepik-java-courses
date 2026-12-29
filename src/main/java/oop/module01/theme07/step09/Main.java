package oop.module01.theme07.step09;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        int[] array = new int[n];

        double avg = 0;
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
            avg += array[i];
        }
        avg /= n;

        int counter = 0;
        for (int i = 0; i < n; i++) {
            if (array[i] > avg) {
                counter++;
            }
        }
        System.out.println(counter);
    }
}
