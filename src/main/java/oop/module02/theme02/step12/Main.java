package oop.module02.theme02.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Echo echo = new Echo();
        echo.repeat(scanner.next(), scanner.nextInt());
    }
}

class Echo {
    public void repeat(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }
}