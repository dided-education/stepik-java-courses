package oop.module01.theme03.step11;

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
                Arguments.of("1", "86400000"),
                // Ноль дней и граница переполнения int между 24 и 25 днями.
                Arguments.of("0", "0"),
                Arguments.of("24", "2073600000"),
                Arguments.of("25", "2160000000"),
                Arguments.of("365", "31536000000"),
                Arguments.of("2147483647", "185542587100800000")
        );
    }
}
