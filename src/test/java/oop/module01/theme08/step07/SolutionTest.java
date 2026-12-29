package oop.module01.theme08.step07;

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
                Arguments.of("2\n1 2\n3 4", "11"),
                // Размерность 1, нулевой вектор, ортогональность и разные знаки произведений.
                Arguments.of("1\n-3\n4", "-12"),
                Arguments.of("3\n0 0 0\n1 -2 3", "0"),
                Arguments.of("2\n2 3\n3 -2", "0"),
                Arguments.of("3\n-1 -2 -3\n-4 -5 -6", "32"),
                Arguments.of("4\n1 0 -2 3\n5 7 4 -2", "-9")
        );
    }
}
