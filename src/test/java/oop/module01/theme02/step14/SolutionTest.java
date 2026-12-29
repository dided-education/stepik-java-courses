package oop.module01.theme02.step14;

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
                Arguments.of("20 21 22", "32"),
                // Каждый класс округляется отдельно, в том числе при нескольких нечётных размерах.
                Arguments.of("1 1 1", "3"),
                Arguments.of("2 2 2", "3"),
                Arguments.of("1 2 2", "3"),
                Arguments.of("2 2 3", "4"),
                Arguments.of("3 5 4", "7"),
                Arguments.of("5 7 9", "12")
        );
    }
}
