package oop.module02.theme04.step07;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        UsdConverter usdConverter = new UsdConverter();
        System.out.println(usdConverter.convert(scanner.nextDouble()));
    }
}

class BaseConverter {
    public double convert(double amount) {
        return amount;
    }
}

class UsdConverter extends BaseConverter {
    @Override
    public double convert(double amount) {
        return amount * 3.3;
    }
}