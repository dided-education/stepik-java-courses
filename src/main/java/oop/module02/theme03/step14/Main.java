package oop.module02.theme03.step14;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Card a = new Card();
        Card b = new Card();
        a.addMoney(1000);
        b.addMoney(500);

        a.transfer(b, scanner.nextInt());

        System.out.println("A: " + a.getBalance() + ", B: " + b.getBalance());
    }
}

class Card {
    private int balance;

    public void addMoney(int amount) {
        balance += amount;
    }

    public int getBalance() {
        return balance;
    }

    public boolean transfer(Card other, int amount) {
        if (amount < 0 || balance < amount) {
            return false;
        }
        balance -= amount;
        other.addMoney(amount);
        return true;
    }
}