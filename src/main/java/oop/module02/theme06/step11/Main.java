package oop.module02.theme06.step11;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i += 2) {
            result.append(text.charAt(i));
        }

        System.out.println(result);
    }
}
