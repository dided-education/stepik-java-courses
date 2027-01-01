package oop.module02.theme08.step12;

public class Main {
    public static void main(String[] args) {
        Object[] materials = {new Wood(), new Stone()};
        for (Object material : materials) {
            if (material instanceof Burnable) {
                System.out.println("Can burn");
            }
        }
    }
}

interface Burnable {
}

class Wood implements Burnable {
}

class Stone {
}
