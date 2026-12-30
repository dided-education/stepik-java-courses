package oop.module02.theme03.step06;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        BankAccount account = new BankAccount();
        account.withdraw(scanner.nextInt());

        System.out.println(account.getBalance());
    }
}

class BankAccount {
    private int balance = 1000;

    public int getBalance() {
        return balance;
    }

    public void withdraw(int amount) {
        if (amount < 0 || amount > balance) {
            return;
        }
        balance -= amount;
    }
}