package oop.module02.theme05.step12;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int type = scanner.nextInt();

        Employee employee;
        if (type == 1) {
            employee = new Developer();
        } else {
            employee = new Manager();
        }

        if (employee instanceof Developer) {
            ((Developer) employee).writeCode();
        } else if (employee instanceof Manager) {
            ((Manager) employee).report();
        }
    }
}

class Employee {
}

class Developer extends Employee {
    public void writeCode() {
        System.out.println("Writing code...");
    }
}

class Manager extends Employee {
    public void report() {
        System.out.println("Creating report...");
    }
}