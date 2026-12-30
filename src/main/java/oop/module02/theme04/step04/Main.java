package oop.module02.theme04.step04;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        LaserPrinter laserPrinter = new LaserPrinter();
        laserPrinter.print();
    }
}

class Printer {
    public void print() {
        System.out.println("Печать документа...");
    }
}

class LaserPrinter extends Printer {
    @Override
    public void print() {
        System.out.println("Лазерная печать в высоком качестве...");
    }
}