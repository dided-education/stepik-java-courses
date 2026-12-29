package oop.module01.theme04.step08;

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
                Arguments.of("5", """
                        5 * 1 = 5
                        5 * 2 = 10
                        5 * 3 = 15
                        5 * 4 = 20
                        5 * 5 = 25
                        5 * 6 = 30
                        5 * 7 = 35
                        5 * 8 = 40
                        5 * 9 = 45
                        5 * 10 = 50"""),
                // Таблицы для нуля, единицы и отрицательного множителя.
                Arguments.of("0", """
                        0 * 1 = 0
                        0 * 2 = 0
                        0 * 3 = 0
                        0 * 4 = 0
                        0 * 5 = 0
                        0 * 6 = 0
                        0 * 7 = 0
                        0 * 8 = 0
                        0 * 9 = 0
                        0 * 10 = 0"""),
                Arguments.of("1", """
                        1 * 1 = 1
                        1 * 2 = 2
                        1 * 3 = 3
                        1 * 4 = 4
                        1 * 5 = 5
                        1 * 6 = 6
                        1 * 7 = 7
                        1 * 8 = 8
                        1 * 9 = 9
                        1 * 10 = 10"""),
                Arguments.of("-3", """
                        -3 * 1 = -3
                        -3 * 2 = -6
                        -3 * 3 = -9
                        -3 * 4 = -12
                        -3 * 5 = -15
                        -3 * 6 = -18
                        -3 * 7 = -21
                        -3 * 8 = -24
                        -3 * 9 = -27
                        -3 * 10 = -30""")
        );
    }
}
