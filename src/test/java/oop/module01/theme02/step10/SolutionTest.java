package oop.module01.theme02.step10;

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
                Arguments.of("1900", "19"),
                // Первый год, границы веков и максимальный положительный int.
                Arguments.of("1", "1"),
                Arguments.of("99", "1"),
                Arguments.of("100", "1"),
                Arguments.of("101", "2"),
                Arguments.of("1901", "20"),
                Arguments.of("2000", "20"),
                Arguments.of("2001", "21"),
                Arguments.of("2147483647", "21474837")
        );
    }
}
