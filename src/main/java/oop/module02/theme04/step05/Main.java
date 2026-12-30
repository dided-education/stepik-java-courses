package oop.module02.theme04.step05;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        UrgentMessage urgentMessage = new UrgentMessage(scanner.next());
        urgentMessage.show();
    }
}

class BaseMessage {
    public void show() {
        System.out.print("Message: ");
    }
}

class UrgentMessage extends BaseMessage {

    private String text;

    public UrgentMessage(String text) {
        this.text = text;
    }

    @Override
    public void show() {
        super.show();
        System.out.printf("%s!", text);
    }
}