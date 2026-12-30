package oop.module02.theme03.step11;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String login = scanner.next();
        String password = scanner.next();

        Account account = new Account(login, password);
        System.out.println(account);
    }
}

class Account {
    private String login;
    private String password;

    public Account(String login, String password) {
        this.login = login;
        this.password = password;
    }

    @Override
    public String toString() {
        return "Login: " + login + ", Pass: " + "*".repeat(password.length());
    }
}
