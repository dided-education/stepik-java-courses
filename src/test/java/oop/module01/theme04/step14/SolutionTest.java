package oop.module01.theme04.step14;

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
                Arguments.of("11", "30"),
                Arguments.of("26", "182"),
                Arguments.of("24", "156"),
                Arguments.of("21", "110"),
                Arguments.of("31", "240"),
                // До первого положительного чётного, на нём и по обе стороны следующего.
                Arguments.of("0", "0"),
                Arguments.of("1", "0"),
                Arguments.of("2", "2"),
                Arguments.of("3", "2"),
                Arguments.of("4", "6"),
                Arguments.of("5", "6"),
                Arguments.of("100", "2550")
        );
    }
}
