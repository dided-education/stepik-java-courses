package oop.module01.theme04.step12;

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
                Arguments.of("1", "Red"),
                // Остальные цвета и значения за обеими границами диапазона 1–3.
                Arguments.of("2", "Yellow"),
                Arguments.of("3", "Green"),
                Arguments.of("0", "Error"),
                Arguments.of("4", "Error"),
                Arguments.of("-1", "Error")
        );
    }
}
