package oop.module01.theme07.step14;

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
                Arguments.of("6\n1 1 2 2 2 3", "3"),
                // Одна группа, только разные элементы и повторы на границах массива.
                Arguments.of("1\n-1", "1"),
                Arguments.of("4\n3 3 3 3", "1"),
                Arguments.of("4\n-3 -1 0 1", "4"),
                Arguments.of("4\n1 1 2 3", "3"),
                Arguments.of("4\n1 2 3 3", "3"),
                Arguments.of("7\n-1 -1 0 0 0 1 1", "3")
        );
    }
}
