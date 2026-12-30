package oop.module02.theme06.step10;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();
        String reversed = new StringBuilder(text).reverse().toString();

        System.out.println(text.equals(reversed) ? "Yes" : "No");
    }
}
