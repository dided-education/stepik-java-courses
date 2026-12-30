package oop.module02.theme02.step03;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        User user = new User(scanner.next(), scanner.next());
        user.display();
    }
}

class User {
    private String login;
    private String pin;

    public User(String login, String pin) {
        this.login = login;
        this.pin = pin;
    }

    public void display() {
        System.out.println(String.format("Login: %s, PIN: %s", login, pin));
    }
}
