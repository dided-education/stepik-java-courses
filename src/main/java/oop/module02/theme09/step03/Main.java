package oop.module02.theme09.step03;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();

        try {
            System.out.println(Integer.parseInt(text) * 2);
        } catch (NumberFormatException e) {
            System.out.println("Not a number");
        }
    }
}
