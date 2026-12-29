package oop.module02.theme01.step08;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        Player player1 = new Player(scanner.next(), scanner.nextInt());
        Player player2 = new Player(scanner.next(), scanner.nextInt());

        System.out.println(player1.compareTo(player2) > 0 ? player1.getName() : player2.getName());
    }
}

class Player implements Comparable<Player> {
    private String name;
    private int score;

    @Override
    public int compareTo(Player player) {
        return Integer.compare(this.score, player.score);
    }

    public Player(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
