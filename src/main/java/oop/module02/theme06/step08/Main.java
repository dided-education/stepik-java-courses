package oop.module02.theme06.step08;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();

        System.out.println(text.replace('a', '*').replace('e', '*').replace('i', '*'));
    }
}
