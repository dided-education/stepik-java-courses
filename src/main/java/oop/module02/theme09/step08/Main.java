package oop.module02.theme09.step08;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int a = scanner.nextInt();

        try {
            if (a % 2 == 0) {
                a = a / 0;
            } else {
                System.out.println("Success");
            }
        } catch (Exception e) {
            System.out.println("Error");
        } finally {
            System.out.println("Done");
        }
    }
}
