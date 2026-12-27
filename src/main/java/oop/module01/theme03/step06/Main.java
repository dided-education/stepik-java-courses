package oop.module01.theme03.step06;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        double a = Double.parseDouble(scanner.next());
        int integerPart = (int) a;
        double fractionalPart = a - integerPart;

        System.out.println(integerPart + " " + fractionalPart);
    }
}
