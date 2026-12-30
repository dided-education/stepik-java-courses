package oop.module02.theme01.step15;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        FamilyAccount husband = new FamilyAccount();
        FamilyAccount wife = new FamilyAccount();

        husband.spend(scanner.nextInt());
        wife.spend(scanner.nextInt());

        System.out.println(FamilyAccount.getMoney());
    }
}

class FamilyAccount {
    private static int money;

    static {
        FamilyAccount.money = 1000;
    }

    public static int getMoney() {
        return FamilyAccount.money;
    }

    public void spend(int amount) {
        money -= amount;
    }
}
