package oop.module02.theme08.step09;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Messenger messenger = scanner.nextInt() == 1 ? new SMS() : new Email();
        scanner.skip("\\s*");
        messenger.send(scanner.nextLine());
    }
}

interface Messenger {
    void send(String m);
}

class SMS implements Messenger {
    @Override
    public void send(String m) {
        System.out.println("SMS: " + m);
    }
}

class Email implements Messenger {
    @Override
    public void send(String m) {
        System.out.println("Email: " + m);
    }
}
