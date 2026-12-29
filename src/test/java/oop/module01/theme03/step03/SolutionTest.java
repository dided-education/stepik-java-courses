package oop.module01.theme03.step03;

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
                Arguments.of("3.14", "3"),
                // Усечение к нулю с обеих сторон и значения за пределами int.
                Arguments.of("0.0", "0"),
                Arguments.of("0.999", "0"),
                Arguments.of("-0.999", "0"),
                Arguments.of("-1.99", "-1"),
                Arguments.of("2.0", "2"),
                Arguments.of("2147483648.75", "2147483648"),
                Arguments.of("-2147483649.5", "-2147483649")
        );
    }
}
