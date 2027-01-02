package oop.module02.theme09.step07;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String a = scanner.next();
        String b = scanner.next();

        try {
            System.out.println(Integer.parseInt(a) / Integer.parseInt(b));
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Data error");
        }
    }
}
