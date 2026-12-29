package oop.module01.theme07.step13;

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
                Arguments.of("5\n1 2 3 4 5", "5 1 2 3 4"),
                // Минимальные длины, одинаковые элементы, повторы и перенос отрицательного числа.
                Arguments.of("1\n3", "3"),
                Arguments.of("2\n1 2", "2 1"),
                Arguments.of("3\n7 7 7", "7 7 7"),
                Arguments.of("4\n0 1 1 -5", "-5 0 1 1"),
                Arguments.of("3\n-2 0 -2", "-2 -2 0")
        );
    }
}
