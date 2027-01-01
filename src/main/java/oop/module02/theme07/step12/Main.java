package oop.module02.theme07.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.useDelimiter("\\A").hasNext() ? scanner.next() : "";
        String deleteExtraSpacesText = text
                .replaceAll("\\s+", " ")
                .replaceAll("^(\\s*)", "")
                .replaceAll("(\\s*)$", "");

        System.out.println(deleteExtraSpacesText);
    }
}
