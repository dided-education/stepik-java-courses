package oop.module01.theme06.step02;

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
                Arguments.of("300", "220 284"),
                // Обе границы строгие. Совершенные числа не образуют пары с собой.
                Arguments.of("1", ""),
                Arguments.of("29", ""),
                Arguments.of("221", ""),
                Arguments.of("284", ""),
                Arguments.of("285", "220 284"),
                Arguments.of("1210", "220 284"),
                Arguments.of("1211", "220 284\n1184 1210")
        );
    }
}
