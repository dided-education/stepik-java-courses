package oop.module02.theme08.step11;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String text = scanner.nextLine();
        TextProcessor[] processors = {new Upper(), new Lower()};
        for (TextProcessor processor : processors) {
            System.out.println(processor.process(text));
        }
    }
}

interface TextProcessor {
    String process(String s);
}

class Upper implements TextProcessor {
    @Override
    public String process(String s) {
        return s.toUpperCase(Locale.ROOT);
    }
}

class Lower implements TextProcessor {
    @Override
    public String process(String s) {
        return s.toLowerCase(Locale.ROOT);
    }
}
