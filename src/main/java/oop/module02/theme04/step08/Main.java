package oop.module02.theme04.step08;

import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String s = scanner.next();
        Video video = new Video(s);
        Audio audio = new Audio(s);

        video.play();
        audio.play();
    }
}

abstract class Content {
    protected String title;

    public Content(String title) {
        this.title = title;
    }

    public abstract void play();
}

class Video extends Content {

    public Video(String title) {
        super(title);
    }

    @Override
    public void play() {
        System.out.printf("Playing video: %s\n", title);
    }
}

class Audio extends Content {

    public Audio(String title) {
        super(title);
    }

    @Override
    public void play() {
        System.out.printf("Tuning audio: %s\n", title);
    }
}
