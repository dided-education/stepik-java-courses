package oop.module01.theme07.step02;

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
                Arguments.of("3\n1 2 3", "6"),
                // Один элемент, нули, отрицательная сумма и взаимная компенсация.
                Arguments.of("1\n0", "0"),
                Arguments.of("1\n-7", "-7"),
                Arguments.of("3\n0 0 0", "0"),
                Arguments.of("4\n-1 -2 -3 -4", "-10"),
                Arguments.of("5\n-8 3 0 2 3", "0"),
                Arguments.of("2\n2147483647 -2147483648", "-1")
        );
    }
}
