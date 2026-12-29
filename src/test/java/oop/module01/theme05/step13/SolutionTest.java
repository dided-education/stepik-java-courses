package oop.module01.theme05.step13;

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
                Arguments.of("100 10 2", "121"),
                // Нулевой срок, нулевая ставка, один год и капитализация процентов.
                Arguments.of("500 12 0", "500"),
                Arguments.of("500 0 5", "500"),
                Arguments.of("0 10 2", "0"),
                Arguments.of("200 15 1", "230"),
                Arguments.of("800 50 3", "2700"),
                Arguments.of("1000 100 4", "16000")
        );
    }
}
