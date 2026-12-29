package oop.module01.theme04.step15;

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
                Arguments.of("2", "**\n**"),
                // Минимальная сторона, нечётный и чётный размеры.
                Arguments.of("1", "*"),
                Arguments.of("3", "***\n***\n***"),
                Arguments.of("4", "****\n****\n****\n****")
        );
    }
}
