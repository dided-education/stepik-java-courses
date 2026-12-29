package oop.module01.theme02.step08;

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
                Arguments.of("10 3 2", "8"),
                Arguments.of("10 11 2", "1"),
                // Достижение вершины в первый день, точное деление и округление вверх.
                Arguments.of("1 1 0", "1"),
                Arguments.of("5 5 4", "1"),
                Arguments.of("6 5 2", "2"),
                Arguments.of("8 5 2", "2"),
                Arguments.of("9 5 2", "3"),
                Arguments.of("11 4 0", "3"),
                Arguments.of("100 99 98", "2")
        );
    }
}
