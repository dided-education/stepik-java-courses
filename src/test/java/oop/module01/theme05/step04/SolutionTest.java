package oop.module01.theme05.step04;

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
                Arguments.of("0", "1"),
                // Знак, смена разряда и оба края диапазона int.
                Arguments.of("-1", "1"),
                Arguments.of("9", "1"),
                Arguments.of("10", "2"),
                Arguments.of("-99", "2"),
                Arguments.of("-100", "3"),
                Arguments.of("1000", "4"),
                Arguments.of("2147483647", "10"),
                Arguments.of("-2147483648", "10")
        );
    }
}
