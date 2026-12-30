package oop.module02.theme03.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Bank bank = new Bank();
        int n = scanner.nextInt();

        for (int i = 0; i < n; i++) {
            bank.addCoins(scanner.nextInt());
        }

        System.out.println(bank.getTotal());
    }
}

class Bank {
    private int total = 0;

    public int getTotal() {
        return total;
    }

    public void addCoins(int count) {
        int bonus = 10;
        total += count + bonus;
    }
}