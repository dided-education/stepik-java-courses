package oop.module02.theme09.step06;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int[] arr = {10, 0};
        int index = scanner.nextInt();

        try {
            System.out.println(100 / arr[index]);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("Index error");
        } catch (ArithmeticException e) {
            System.out.println("Math error");
        } catch (Exception e) {
            System.out.println("Unknown error");
        }
    }
}
