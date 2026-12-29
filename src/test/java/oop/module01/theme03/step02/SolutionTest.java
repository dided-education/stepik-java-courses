package oop.module01.theme03.step02;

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
                Arguments.of("A", "65"),
                // Края печатного диапазона ASCII без пробелов, цифры и регистр букв.
                Arguments.of("!", "33"),
                Arguments.of("0", "48"),
                Arguments.of("9", "57"),
                Arguments.of("Z", "90"),
                Arguments.of("a", "97"),
                Arguments.of("z", "122"),
                Arguments.of("~", "126")
        );
    }
}
