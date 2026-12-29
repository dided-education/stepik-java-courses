package oop.module01.theme05.step11;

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
                Arguments.of("2", "Prime"),
                // Соседние простые и составные числа, квадрат простого и произведение разных простых.
                Arguments.of("3", "Prime"),
                Arguments.of("4", "Composite"),
                Arguments.of("9", "Composite"),
                Arguments.of("25", "Composite"),
                Arguments.of("49", "Composite"),
                Arguments.of("77", "Composite"),
                Arguments.of("97", "Prime"),
                Arguments.of("2147483647", "Prime")
        );
    }
}
