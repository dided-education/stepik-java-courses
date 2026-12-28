package oop.module01.theme03.step09;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        char ch = scanner.next().charAt(0);

        System.out.println((char) (ch + 32));
    }
}
