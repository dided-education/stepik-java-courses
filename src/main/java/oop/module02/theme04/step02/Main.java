package oop.module02.theme04.step02;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Admin admin = new Admin(scanner.next());
        admin.login();
        admin.ban();
    }
}

class User {
    protected String login;

    public User(String login) {
        this.login = login;
    }

    public void login() {
        System.out.printf("User %s вошел в систему\n", login);
    }
}

class Admin extends User {

    public Admin(String login) {
        super(login);
    }

    public void ban() {
        System.out.printf("Admin %s заблокировал пользователя\n", login);
    }
}