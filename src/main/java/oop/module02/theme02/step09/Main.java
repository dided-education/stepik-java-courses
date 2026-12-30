package oop.module02.theme02.step09;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Door door = new Door();
        int n = scanner.nextInt();

        if (n == 1) {
            door.open();
        } else {
            door.close();
        }
        door.check();
    }
}

class Door {
    private boolean isOpen = false;

    public void open() {
        isOpen = true;
    }

    public  void close() {
        isOpen = false;
    }

    public void check() {
        System.out.println(isOpen ? "Open" : "Closed");
    }
}