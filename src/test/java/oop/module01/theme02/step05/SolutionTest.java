package oop.module01.theme02.step05;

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
                Arguments.of("1", "2"),
                // Ноль, отрицательные числа и границы без переполнения при сдвиге на три бита.
                Arguments.of("0", "0"),
                Arguments.of("-1", "-2"),
                Arguments.of("13", "26"),
                Arguments.of("-17", "-34"),
                Arguments.of("268435455", "536870910"),
                Arguments.of("-268435456", "-536870912")
        );
    }
}
