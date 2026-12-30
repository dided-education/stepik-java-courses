package oop.module02.theme03.step10;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Time time = new Time();
        time.setHours(scanner.nextInt());
        time.setMinutes(scanner.nextInt());

        System.out.println(time);
    }
}

class Time {
    private int hours;
    private int minutes;

    public void setHours(int hours) {
        if (hours < 0 || hours > 23) {
            this.hours = 0;
        } else {
            this.hours = hours;
        }
    }

    public void setMinutes(int minutes) {
        if (minutes < 0 || minutes > 59) {
            this.minutes = 0;
        } else {
            this.minutes = minutes;
        }
    }

    @Override
    public String toString() {
        return hours + ":" + minutes;
    }
}