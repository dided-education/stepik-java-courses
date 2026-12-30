package oop.module02.theme04.step11;

public class Main {
    public static void main(String[] args) {
        Update update = new Update();
        update.printVersions();
    }
}

class Software {
    String version = "v1";
}

class Update extends Software {
    String version = "v2";

    void printVersions() {
        System.out.printf("Current: %s, Previous: %s%n", this.version, super.version);
    }
}