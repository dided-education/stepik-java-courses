package oop.module01.theme02.step08;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int length = scanner.nextInt();
        int a = scanner.nextInt();
        int b = scanner.nextInt();

        if (a >= length) {
            System.out.println(1);
        } else {
            // " + (a - b) - 1" нужно для округления вверх
            System.out.println((length - a + (a - b) - 1) / (a - b) + 1);
        }
    }
}
