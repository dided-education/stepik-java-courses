package oop.module01.theme07.step16;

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
                Arguments.of("4\n1 1 1 1", "1 2 3 4"),
                // Один элемент, нулевые приращения, смена знака и убывающие суммы.
                Arguments.of("1\n-5", "-5"),
                Arguments.of("3\n0 0 0", "0 0 0"),
                Arguments.of("3\n10 20 30", "10 30 60"),
                Arguments.of("4\n-1 -2 -3 -4", "-1 -3 -6 -10"),
                Arguments.of("5\n3 -5 0 2 1", "3 -2 -2 0 1")
        );
    }
}
