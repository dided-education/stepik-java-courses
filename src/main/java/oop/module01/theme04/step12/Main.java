package oop.module01.theme04.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        String color = "";
        switch (n) {
            case 1:
                color = "Red";
                break;
            case 2:
                color = "Yellow";
                break;
            case 3:
                color = "Green";
                break;
            default:
                color = "Error";
        }

        System.out.println(color);
    }
}
