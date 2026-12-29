package oop.module01.theme05.step05;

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
                Arguments.of("1 5", "15"),
                // Совпадающие границы, отрицательный диапазон и переход через ноль.
                Arguments.of("0 0", "0"),
                Arguments.of("7 7", "7"),
                Arguments.of("-5 -5", "-5"),
                Arguments.of("-4 -1", "-10"),
                Arguments.of("-3 3", "0"),
                Arguments.of("-2 4", "7"),
                Arguments.of("4 5", "9")
        );
    }
}
