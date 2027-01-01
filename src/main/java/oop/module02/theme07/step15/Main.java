package oop.module02.theme07.step15;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();

        Pattern pattern = Pattern.compile("^(?=.*\\d)(?=.*[A-Z])(?=.*[@#$%^&+=]).{8,}$");
        Matcher matcher = pattern.matcher(text);

        if (matcher.matches()) {
            System.out.println("Strong");
        } else {
            System.out.println("Weak");
        }
    }
}
