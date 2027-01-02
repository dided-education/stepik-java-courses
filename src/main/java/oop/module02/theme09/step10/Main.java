package oop.module02.theme09.step10;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        try {
            String text = scanner.nextLine();
            throw new RuntimeException("Bad input: " + text);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
