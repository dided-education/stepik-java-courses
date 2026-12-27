package oop.module01.theme03.step05;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        char a = scanner.next().charAt(0);

        System.out.println((char) (a + 1));
    }
}
