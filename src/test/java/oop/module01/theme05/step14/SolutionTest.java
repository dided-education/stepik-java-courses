package oop.module01.theme05.step14;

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
                Arguments.of("1234", "2"),
                // Сам ноль, только нечётные или чётные цифры, нули внутри и знак числа.
                Arguments.of("0", "1"),
                Arguments.of("1", "0"),
                Arguments.of("8", "1"),
                Arguments.of("13579", "0"),
                Arguments.of("24680", "5"),
                Arguments.of("1002", "3"),
                Arguments.of("-204", "3"),
                Arguments.of("-135", "0")
        );
    }
}
