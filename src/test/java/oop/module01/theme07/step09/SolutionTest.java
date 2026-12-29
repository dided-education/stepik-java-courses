package oop.module01.theme07.step09;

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
                Arguments.of("5\n1 2 3 4 5", "2"),
                // Равенство среднему, дробное отрицательное среднее и повторяющиеся максимумы.
                Arguments.of("1\n9", "0"),
                Arguments.of("3\n-4 -4 -4", "0"),
                Arguments.of("3\n0 1 2", "1"),
                Arguments.of("2\n-2 -1", "1"),
                Arguments.of("4\n-5 -1 -1 -1", "3"),
                Arguments.of("4\n0 3 3 3", "3"),
                Arguments.of("2\n2147483646 2147483647", "1")
        );
    }
}
