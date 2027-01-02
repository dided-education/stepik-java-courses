package oop.module02.theme09.step09;

public class Main {
    public static void main(String[] args) {
        try (Box box = new Box()) {
            System.out.println("Working");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}

class Box implements AutoCloseable {

    public Box() {
        System.out.println("Opened");
    }

    @Override
    public void close() throws Exception {
        System.out.println("Closed");
    }
}