package oop.module02.theme06.step07;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String email = scanner.next();
        int domainStart = email.indexOf('@') + 1;

        System.out.println(email.substring(domainStart));
    }
}
