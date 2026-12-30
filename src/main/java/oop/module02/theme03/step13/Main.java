package oop.module02.theme03.step13;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Passport passport = new Passport(scanner.next());
        passport.setActive(scanner.nextInt() == 1);

        String status = passport.isActive() ? "Active" : "Banned";
        System.out.println(passport.getSeries() + " - " + status);
    }
}

class Passport {
    private final String series;
    private boolean isActive;

    public Passport(String series) {
        this.series = series;
    }

    public String getSeries() {
        return series;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
}