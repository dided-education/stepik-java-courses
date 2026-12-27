package utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;

public class ConsoleUtils {

    private ConsoleUtils() {
    }

    /**
     * Запускает консольную программу с заданными входными данными
     * и возвращает результат её выполнения.
     *
     * @param input   входные данные
     * @param program запускаемая программа
     */
    public static String run(String input, Runnable program) {
        InputStream originalIn = System.in;
        PrintStream originalOut = System.out;

        ByteArrayInputStream inputStream = new ByteArrayInputStream(
                input.getBytes(StandardCharsets.UTF_8)
        );

        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();

        try (PrintStream printStream = new PrintStream(
                outputStream, true, StandardCharsets.UTF_8
        )) {
            System.setIn(inputStream);
            System.setOut(printStream);

            program.run();

            return outputStream
                    .toString(StandardCharsets.UTF_8)
                    .replace("\r\n", "\n")
                    .stripTrailing();

        } finally {
            System.setIn(originalIn);
            System.setOut(originalOut);
        }
    }
}