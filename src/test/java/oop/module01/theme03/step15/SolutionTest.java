package oop.module01.theme03.step15;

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
                Arguments.of("3 4", "5"),
                // Округление вниз и вверх, перестановка катетов и большие квадраты.
                Arguments.of("1 1", "1"),
                Arguments.of("1 2", "2"),
                Arguments.of("2 2", "3"),
                Arguments.of("4 3", "5"),
                Arguments.of("5 12", "13"),
                Arguments.of("30000 40000", "50000")
        );
    }
}
