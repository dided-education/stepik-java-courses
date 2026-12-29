package oop.module01.theme02.step10;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        long year = scanner.nextLong();

        System.out.println((year + 99) / 100);
    }
}
