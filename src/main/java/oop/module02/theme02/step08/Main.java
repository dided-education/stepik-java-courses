package oop.module02.theme02.step08;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Bank bank = new Bank();
        bank.deposit(scanner.nextInt());
        bank.printBalance();
    }
}

class Bank {
    private int balance = 0;

    public void deposit(int sum) {
        balance += sum;
    }

    public void printBalance() {
        System.out.println(balance);
    }
}