package oop.module02.theme07.step08;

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
        String deleteRepeatText = text.replaceAll("\\b(\\w+)(\\s+\\1\\b)+", "$1");

        System.out.println(deleteRepeatText);
    }
}
