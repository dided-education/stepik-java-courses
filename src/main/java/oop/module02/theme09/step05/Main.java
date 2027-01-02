package oop.module02.theme09.step05;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();
        if ("null".equals(text)) {
            text = null;
        }

        try {
            System.out.println(text.length());
        } catch (NullPointerException e) {
            System.out.println("String is null");
        }
    }
}
