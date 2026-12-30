package oop.module02.theme04.step03;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Report report = new Report(scanner.next(), scanner.nextInt());
        System.out.printf("Report: %s, Pages: %d\n", report.getTitle(), report.getPages());
    }
}

class Document {
    protected String title;

    public Document(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }
}

class Report extends Document {

    protected int pages;

    public Report(String title, int pages) {
        super(title);
        this.pages = pages;
    }

    public int getPages() {
        return pages;
    }
}