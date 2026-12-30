package oop.module02.theme06.step13;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String[] numbers = scanner.nextLine().split(",");
        long sum = 0;

        for (String number : numbers) {
            sum += Long.parseLong(number.strip());
        }

        System.out.println(sum);
    }
}
