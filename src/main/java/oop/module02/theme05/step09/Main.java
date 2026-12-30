package oop.module02.theme05.step09;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Object[] data = new Object[5];
        for (int i = 0; i < data.length; i++) {
            if (scanner.hasNextInt()) {
                data[i] = scanner.nextInt();
            } else {
                data[i] = scanner.next();
            }
        }

        int sum = 0;
        for (Object o : data) {
            if (o instanceof Integer) {
                sum += (Integer) o;
            }
        }

        System.out.println(sum);
    }
}
