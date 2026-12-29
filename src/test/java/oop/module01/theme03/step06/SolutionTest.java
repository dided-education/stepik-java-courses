package oop.module01.theme03.step06;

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
                Arguments.of("5.75", "5 0.75"),
                // Ноль, числа меньше единицы, целое значение и отрицательная дробь.
                Arguments.of("0.0", "0 0.0"),
                Arguments.of("0.125", "0 0.125"),
                Arguments.of("-0.5", "0 -0.5"),
                Arguments.of("7.0", "7 0.0"),
                Arguments.of("-3.25", "-3 -0.25"),
                Arguments.of("99.875", "99 0.875")
        );
    }
}
