package oop.module02.theme07.step10;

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
        Pattern pattern = Pattern.compile("([0-1][0-9]|2[0-3]):[0-5][0-9]");
        Matcher matcher = pattern.matcher(text);

        System.out.println(matcher.matches());
    }
}
