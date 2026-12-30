package oop.module02.theme06.step04;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String fileName = scanner.nextLine();

        System.out.println(fileName.endsWith(".java"));
    }
}
