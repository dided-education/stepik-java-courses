package oop.module01.theme02.step13;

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
                Arguments.of("1 1 1 2 2 2", "3661"),
                // Одна секунда, переход через минуту и час, максимальный интервал в сутках.
                Arguments.of("0 0 0 0 0 1", "1"),
                Arguments.of("0 0 59 0 1 0", "1"),
                Arguments.of("12 59 59 13 0 0", "1"),
                Arguments.of("1 50 45 3 10 15", "4770"),
                Arguments.of("0 0 0 23 59 59", "86399")
        );
    }
}
