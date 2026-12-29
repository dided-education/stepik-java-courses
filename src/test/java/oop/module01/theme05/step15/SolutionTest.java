package oop.module01.theme05.step15;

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
                Arguments.of("1 2 3 4 5 0", "4"),
                // Два элемента, убывание, отрицательные числа и повторы второго максимума.
                Arguments.of("2 1 0", "1"),
                Arguments.of("1 2 0", "1"),
                Arguments.of("9 7 4 1 0", "7"),
                Arguments.of("-3 -8 -1 0", "-3"),
                Arguments.of("-5 8 -2 0", "-2"),
                Arguments.of("8 2 7 7 0", "7"),
                Arguments.of("4 1 9 3 8 0", "8")
        );
    }
}
