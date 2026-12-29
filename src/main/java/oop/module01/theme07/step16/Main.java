package oop.module01.theme07.step16;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        int[] prefix = new int[n];

        prefix[0] = scanner.nextInt();
        for (int i = 1; i < n; i++) {
            prefix[i] = prefix[i - 1] + scanner.nextInt();
        }

        for (int i = 0; i < n; ++i) {
            System.out.print(prefix[i] + " ");
        }
    }
}
