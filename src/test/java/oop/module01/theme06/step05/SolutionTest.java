package oop.module01.theme06.step05;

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
                Arguments.of("100", "1 2 3 4 5 6 7 8 9"),
                Arguments.of("153", "1 2 3 4 5 6 7 8 9 153"),
                // Границы разрядов и включение самого N, если оно является числом Армстронга.
                Arguments.of("1", "1"),
                Arguments.of("9", "1 2 3 4 5 6 7 8 9"),
                Arguments.of("10", "1 2 3 4 5 6 7 8 9"),
                Arguments.of("152", "1 2 3 4 5 6 7 8 9"),
                Arguments.of("370", "1 2 3 4 5 6 7 8 9 153 370"),
                Arguments.of("371", "1 2 3 4 5 6 7 8 9 153 370 371"),
                Arguments.of("1634", "1 2 3 4 5 6 7 8 9 153 370 371 407 1634")
        );
    }
}
