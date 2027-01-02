package oop.module02.theme09.step13;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String login = scanner.next();
        String password = scanner.next();

        try {
            auth(login, password);
            System.out.println("Welcome");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    private static void auth(String login, String password) throws Exception {
        if (!Objects.equals(login, "admin")) {
            throw new Exception("Bad login");
        }
        if (!Objects.equals(password, "123")) {
            throw new Exception("Bad password");
        }
    }
}
