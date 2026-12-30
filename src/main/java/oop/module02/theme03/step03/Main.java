package oop.module02.theme03.step03;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Person person = new Person();

        if (person.setAge(scanner.nextInt())) {
            System.out.println(person.getAge());
        }
    }
}

class Person {
    private int age;

    public int getAge() {
        return age;
    }

    public boolean setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
            return true;
        }
        System.out.println("Недопустимый возраст");
        return false;
    }
}