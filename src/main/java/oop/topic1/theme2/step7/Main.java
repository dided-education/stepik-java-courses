package oop.topic1.theme2.step7;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int money = scanner.nextInt();

        int[] banknotes = new int[] {100, 50, 10, 1};
        for (int banknote: banknotes) {
            System.out.print(money / banknote + " ");
            money %= banknote;
        }
    }
}