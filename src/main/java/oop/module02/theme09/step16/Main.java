package oop.module02.theme09.step16;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int a = scanner.nextInt();

        try {
            myAssert(a >= 0, "Negative balance");
            System.out.println("Approved");
        } catch (AssertionError e) {
            System.out.println(e.getMessage());
        }
    }

    private static void myAssert(boolean condition, String msg) {
        if (!condition) {
            throw new AssertionError(msg);
        }
    }
}
