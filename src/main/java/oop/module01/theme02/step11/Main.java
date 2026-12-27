package oop.module01.theme02.step11;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        int number = scanner.nextInt();
        int answer = 0;

        while (number > 0) {
            answer = answer * 10 + (number % 10);
            number /= 10;
        }

        System.out.println(answer);
    }
}
