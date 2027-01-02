package oop.module02.theme09.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();

        try {
            parse(text);
            System.out.println("Valid");
        } catch (Exception e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }

    private static void parse(String s) throws Exception {
        if (s.length() < 3) {
            throw new Exception("Too short");
        }
    }
}
