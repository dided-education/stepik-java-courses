package oop.module02.theme03.step04;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Lamp lamp = new Lamp();
        lamp.setOn(scanner.nextBoolean());

        if (lamp.isOn()) {
            System.out.println("Light");
        } else {
            System.out.println("Dark");
        }
    }
}

class Lamp {
    private boolean isOn;

    public boolean isOn() {
        return isOn;
    }

    public void setOn(boolean isOn) {
        this.isOn = isOn;
    }
}