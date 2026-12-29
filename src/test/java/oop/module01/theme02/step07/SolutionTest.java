package oop.module01.theme02.step07;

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
                Arguments.of("163", "1 1 1 3"),
                // По обе стороны номиналов 1, 10, 50 и 100, затем несколько сотен с остатком.
                Arguments.of("0", "0 0 0 0"),
                Arguments.of("1", "0 0 0 1"),
                Arguments.of("9", "0 0 0 9"),
                Arguments.of("10", "0 0 1 0"),
                Arguments.of("11", "0 0 1 1"),
                Arguments.of("49", "0 0 4 9"),
                Arguments.of("50", "0 1 0 0"),
                Arguments.of("51", "0 1 0 1"),
                Arguments.of("99", "0 1 4 9"),
                Arguments.of("100", "1 0 0 0"),
                Arguments.of("101", "1 0 0 1"),
                Arguments.of("279", "2 1 2 9")
        );
    }
}
