package oop.module01.theme03.step03;

import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);

        long a = (long) Double.parseDouble(scanner.next());
        System.out.println(a);
    }
}
