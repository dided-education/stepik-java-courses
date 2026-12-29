package oop.module01.theme08.step01;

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
                Arguments.of("2 2\n1 2 3 4", "10"),
                // Матрица 1×1, одна строка, один столбец и прямоугольники разной ориентации.
                Arguments.of("1 1\n-5", "-5"),
                Arguments.of("1 4\n1 -2 3 -4", "-2"),
                Arguments.of("3 1\n4\n0\n-4", "0"),
                Arguments.of("2 3\n0 0 0\n0 0 0", "0"),
                Arguments.of("3 2\n1 -2\n3 -4\n5 6", "9")
        );
    }
}
