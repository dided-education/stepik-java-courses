package oop.module01.theme04.step09;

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
                Arguments.of("6", "1 2 3 6"),
                Arguments.of("13", "1 13"),
                Arguments.of("20", "1 2 4 5 10 20"),
                // Единица, наименьшее простое число и полные квадраты без повторения корня.
                Arguments.of("1", "1"),
                Arguments.of("2", "1 2"),
                Arguments.of("4", "1 2 4"),
                Arguments.of("36", "1 2 3 4 6 9 12 18 36"),
                Arguments.of("49", "1 7 49")
        );
    }
}
