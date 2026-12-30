package oop.module02.theme01.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        Lamp lamp = new Lamp();

        for (int i = 0; i < n; i++) {
            lamp.toggle();
        }

        System.out.println(lamp.isOn() ? "On" : "Off");
    }
}

class Lamp {
    private boolean isOn;

    public Lamp() {
        this.isOn = false;
    }

    public void toggle() {
        isOn = !isOn;
    }

    public boolean isOn() {
        return isOn;
    }
}