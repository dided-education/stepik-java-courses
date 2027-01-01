package oop.module02.theme08.step10;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Student first = new Student(scanner.next(), scanner.nextInt());
        Student second = new Student(scanner.next(), scanner.nextInt());
        Student best = first.compareTo(second) >= 0 ? first : second;
        System.out.println(best.getName());
    }
}

class Student implements Comparable<Student> {
    private final String name;
    private final int score;

    Student(String name, int score) {
        this.name = name;
        this.score = score;
    }

    String getName() {
        return name;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(score, other.score);
    }
}
