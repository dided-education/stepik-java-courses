package oop.module01.theme08.step03;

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
                Arguments.of("3\n1 2 3\n4 5 6\n7 8 9", "15"),
                // Матрица 1×1, нулевая диагональ, отрицательные элементы и ненулевые значения вне диагонали.
                Arguments.of("1\n-4", "-4"),
                Arguments.of("2\n0 9\n8 0", "0"),
                Arguments.of("2\n4 20\n30 -4", "0"),
                Arguments.of("3\n-5 2 3\n4 -2 6\n7 8 -1", "-8"),
                Arguments.of("4\n1 0 0 0\n0 2 0 0\n0 0 3 0\n0 0 0 4", "10")
        );
    }
}
