package oop.module02.theme06.step06;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String first = scanner.next();
        String second = scanner.next();

        System.out.println(first.equalsIgnoreCase(second) ? "Equal" : "Different");
    }
}
