package oop.module02.theme04.step06;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Smartphone smartphone = new Smartphone(scanner.next(), scanner.nextInt());
        smartphone.info();
    }
}

class Device {
    protected String brand;

    public Device(String brand) {
        this.brand = brand;
    }
}

class Smartphone extends Device {
    protected int batteryLife;

    public Smartphone(String brand, int batteryLife) {
        super(brand);
        this.batteryLife = batteryLife;
    }

    public void info() {
        System.out.printf("%s - %d%%\n", brand, batteryLife);
    }
}