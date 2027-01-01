package oop.module02.theme08.step08;

public class Main {
    public static void main(String[] args) {
        Logger logger = new ConsoleLogger();
        logger.info("Test");
    }
}

interface Logger {
    void log(String msg);

    default void info(String msg) {
        log("INFO: " + msg);
    }
}

class ConsoleLogger implements Logger {
    @Override
    public void log(String msg) {
        System.out.println(msg);
    }
}
