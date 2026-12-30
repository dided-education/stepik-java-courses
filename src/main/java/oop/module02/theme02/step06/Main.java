package oop.module02.theme02.step06;

public class Main {
    public static void main(String[] args) {
        Robot robot = new Robot();
        robot.dance();
    }
}

class Robot {

    public void dance() {
        stepLeft();
        stepRight();
        stepLeft();
    }

    public void stepRight() {
        System.out.println("Right");
    }

    public void stepLeft() {
        System.out.println("Left");
    }
}
