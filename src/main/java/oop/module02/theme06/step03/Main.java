package oop.module02.theme06.step03;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();
        char symbol = scanner.nextLine().charAt(0);

        System.out.println(text.indexOf(symbol));
    }
}
