package oop.module02.theme02.step05;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Printer printer = new Printer();

        printer.setWord(scanner.next());
        printer.printWord();

        printer.setWord(scanner.next());
        printer.printWord();

        printer.setWord(scanner.next());
        printer.printWord();
    }
}

class Printer {
    private String word;

    public void printWord() {
        System.out.println(word);
    }

    public void setWord(String word) {
        this.word = word;
    }
}