package oop.module02.theme08.step06;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int amount = scanner.nextInt();
        Payment[] payments = {new CreditCard(), new PayPal()};
        for (Payment payment : payments) {
            payment.pay(amount);
        }
    }
}

interface Payment {
    void pay(int amount);
}

class CreditCard implements Payment {
    @Override
    public void pay(int amount) {
        System.out.println("Card pay: " + amount);
    }
}

class PayPal implements Payment {
    @Override
    public void pay(int amount) {
        System.out.println("PayPal pay: " + amount);
    }
}
