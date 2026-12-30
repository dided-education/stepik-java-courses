package oop.module02.theme03.step09;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String name = scanner.next();
        int salary = scanner.nextInt();

        Worker worker = new Worker(name, salary);
        System.out.println(worker);
    }
}

class Worker {
    private String name;
    private int salary;

    public Worker(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Worker: " + name + ", Salary: $" + salary;
    }
}