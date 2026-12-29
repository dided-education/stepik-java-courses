package oop.module01.theme05.step02;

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
                Arguments.of("2 10", "1024"),
                // Нулевая и единичная степени, знаки основания, чётность и результат типа long.
                Arguments.of("7 0", "1"),
                Arguments.of("-3 1", "-3"),
                Arguments.of("0 5", "0"),
                Arguments.of("1 100", "1"),
                Arguments.of("-2 3", "-8"),
                Arguments.of("-2 4", "16"),
                Arguments.of("2 31", "2147483648"),
                Arguments.of("2 62", "4611686018427387904")
        );
    }
}
