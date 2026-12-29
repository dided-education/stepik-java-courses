package oop.module01.theme04.step11;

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
                Arguments.of("1 2 3 0", "3"),
                Arguments.of("0", "0"),
                Arguments.of("-5 -2 0", "-2"),
                Arguments.of("45 100 3 38 7 0", "100"),
                Arguments.of("78 2 61 92 83 0", "92"),
                Arguments.of("100 18 68 55 25 0", "100"),
                // Один элемент, повтор максимума, смена знака и остановка на первом нуле.
                Arguments.of("7 0", "7"),
                Arguments.of("-9 0", "-9"),
                Arguments.of("-8 -12 -10 0", "-8"),
                Arguments.of("4 -1 4 0", "4"),
                Arguments.of("-1 2 0 99", "2"),
                Arguments.of("-2147483648 0", "-2147483648")
        );
    }
}
