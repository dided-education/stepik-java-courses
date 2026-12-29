package oop.module01.theme06.step03;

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
                Arguments.of("38", "2"),
                // Одна цифра, переход к двум, кратное девяти и несколько итераций.
                Arguments.of("0", "0"),
                Arguments.of("1", "1"),
                Arguments.of("9", "9"),
                Arguments.of("10", "1"),
                Arguments.of("99", "9"),
                Arguments.of("999999999", "9"),
                Arguments.of("1000000000", "1"),
                Arguments.of("2147483647", "1")
        );
    }
}
