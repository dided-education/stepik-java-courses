package oop.module01.theme07.step03;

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
                Arguments.of("4\n1 2 3 4", "4 3 2 1"),
                // Один и два элемента, нечётная длина, повторы и палиндром.
                Arguments.of("1\n-7", "-7"),
                Arguments.of("2\n0 -1", "-1 0"),
                Arguments.of("3\n3 3 3", "3 3 3"),
                Arguments.of("5\n-2 4 4 0 7", "7 0 4 4 -2"),
                Arguments.of("3\n1 0 1", "1 0 1")
        );
    }
}
