package oop.module02.theme03.step15;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Thermostat thermostat = new Thermostat();
        thermostat.setFahrenheit(scanner.nextDouble());

        System.out.println(thermostat.getCelsius());
    }
}

class Thermostat {
    private double celsius;

    public double getCelsius() {
        return celsius;
    }

    public void setCelsius(double t) {
        this.celsius = t;
    }

    public double getFahrenheit() {
        return celsius * 1.8 + 32;
    }

    public void setFahrenheit(double f) {
        this.celsius = (f - 32) / 1.8;
    }
}