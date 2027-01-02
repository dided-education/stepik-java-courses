package oop.module02.theme09.step15;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String password = scanner.nextLine();
        try {
            if (password.length() < 8) {
                throw new ShortPasswordException();
            }
            Pattern pattern = Pattern.compile("^(?=.*\\d).*");
            Matcher matcher = pattern.matcher(password);

            if (!matcher.matches()) {
                throw new WeakPasswordException();
            }

            System.out.println("Good");
        } catch (ShortPasswordException e) {
            System.out.println("Short");
        } catch (WeakPasswordException e) {
            System.out.println("Weak");
        }
    }
}

class ShortPasswordException extends Exception {}

class WeakPasswordException extends Exception {}
