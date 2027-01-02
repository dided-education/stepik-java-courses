package oop.module02.theme09.step14;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int age = scanner.nextInt();

        try {
            if (age < 18) {
                throw new InvalidAgeException("");
            }
            System.out.println("Granted");
        } catch (InvalidAgeException e) {
            System.out.println("Access denied");
        }
    }
}

class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}