package oop.module01.theme08.step04;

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
                Arguments.of("3\n0 1 2\n1 0 3\n2 3 0", "YES"),
                // Разные значения на диагонали и нарушения симметрии в ближних и дальних парах.
                Arguments.of("1\n-7", "YES"),
                Arguments.of("2\n1 2\n3 4", "NO"),
                Arguments.of("2\n1 -3\n-3 7", "YES"),
                Arguments.of("3\n0 0 1\n0 0 0\n0 0 0", "NO"),
                Arguments.of("3\n1 2 3\n2 4 5\n3 6 7", "NO"),
                Arguments.of("3\n0 0 0\n0 0 0\n0 0 0", "YES")
        );
    }
}
