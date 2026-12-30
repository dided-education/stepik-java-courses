package oop.module02.theme01.step11;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        int n = scanner.nextInt();
        for (int i = 0; i < n; i++) {
            new Item();
        }

        System.out.println(Item.getCount());
    }
}

class Item {
    private static int count = 0;

    public static int getCount() {
        return count;
    }

    public Item() {
        count++;
    }
}
