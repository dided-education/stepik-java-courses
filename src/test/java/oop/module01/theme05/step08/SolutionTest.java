package oop.module01.theme05.step08;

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
                Arguments.of("123", "321"),
                // Одна цифра, конечные и внутренние нули, палиндром и большое число.
                Arguments.of("1", "1"),
                Arguments.of("9", "9"),
                Arguments.of("10", "1"),
                Arguments.of("500", "5"),
                Arguments.of("1002", "2001"),
                Arguments.of("1221", "1221"),
                Arguments.of("12030", "3021"),
                Arguments.of("1000000000", "1")
        );
    }
}
