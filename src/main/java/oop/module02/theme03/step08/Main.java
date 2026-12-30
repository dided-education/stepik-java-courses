package oop.module02.theme03.step08;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Gun gun = new Gun();
        gun.addAmmo(scanner.nextInt());
        gun.addAmmo(scanner.nextInt());

        System.out.println(gun.getAmmo());
    }
}

class Gun {
    private int ammo = 0;

    public int getAmmo() {
        return ammo;
    }

    public void addAmmo(int count) {
        if (count <= 0) {
            return;
        }
        ammo = Math.min(10, ammo + count);
    }
}
