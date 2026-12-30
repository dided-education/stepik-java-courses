package oop.module02.theme04.step13;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String s = scanner.nextLine();

        Formatter bracket = new BracketFormatter();
        Formatter star = new StarFormatter();

        System.out.println(bracket.format(s));
        System.out.println(star.format(s));
    }
}

abstract class Formatter {
    abstract String format(String s);
}

class BracketFormatter extends Formatter {
    @Override
    String format(String s) {
        return "[" + s + "]";
    }
}

class StarFormatter extends Formatter {
    @Override
    String format(String s) {
        return "***" + s + "***";
    }
}