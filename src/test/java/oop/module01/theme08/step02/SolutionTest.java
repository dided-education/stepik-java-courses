package oop.module01.theme08.step02;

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
                Arguments.of("2 2\n1 5 3 4", "0 1"),
                // Углы, отрицательные значения и первый максимум при обходе по строкам.
                Arguments.of("1 1\n-2147483648", "0 0"),
                Arguments.of("1 4\n1 9 0 9", "0 1"),
                Arguments.of("3 1\n-4\n-3\n-1", "2 0"),
                Arguments.of("2 3\n7 7 7\n7 7 7", "0 0"),
                Arguments.of("2 3\n0 1 9\n9 2 3", "0 2"),
                Arguments.of("3 2\n-9 -8\n-7 -6\n-5 -4", "2 1")
        );
    }
}
