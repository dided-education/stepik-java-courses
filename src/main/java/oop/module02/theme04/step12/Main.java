package oop.module02.theme04.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        double income = scanner.nextDouble();
        Tax tax = income > 10000 ? new HighTax() : new Tax();

        System.out.println(tax.calculate(income));
    }
}

class Tax {
    double calculate(double income) {
        return income * 0.13;
    }
}

class HighTax extends Tax {
    @Override
    double calculate(double income) {
        return income * 0.20;
    }
}