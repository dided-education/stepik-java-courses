package oop.module02.theme01.step09;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Team team = new Team(scanner.next(), scanner.next(), scanner.next());

        for (int i = 2; i >= 0; i--) {
            System.out.print(team.getPlayers()[i] + " ");
        }
    }
}

class Team {
    private String[] players;

    public Team(String... players) {
        this.players = players;
    }

    public String[] getPlayers() {
        return players;
    }
}
