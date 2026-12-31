package oop.module02.theme07.step03;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import utils.ConsoleUtils;

import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(String input, String output) {
        String actual = ConsoleUtils.run(
                input,
                () -> Main.main(new String[0])
        );

        Assertions.assertEquals(output, actual);
    }

    static Stream<Arguments> arguments() {
        return Stream.of(
                Arguments.of("I love Java!", "Found"),
                Arguments.of("JAVA", "Found"),
                Arguments.of("java is fun", "Found"),
                Arguments.of("Я учу (jAvA).", "Found"),
                Arguments.of("JavaScript и Java", "Found"),
                Arguments.of("JavaScript", "Not found"),
                Arguments.of("MyJava", "Not found"),
                Arguments.of("Java17", "Not found"),
                Arguments.of("Kotlin", "Not found"),
                Arguments.of("\n", "Not found")
        );
    }
}
