package oop.module01.theme03.step12;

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
                Arguments.of("127", "127"),
                // Переходы через границы byte, полный оборот и большие значения int.
                Arguments.of("0", "0"),
                Arguments.of("126", "126"),
                Arguments.of("128", "-128"),
                Arguments.of("129", "-127"),
                Arguments.of("255", "-1"),
                Arguments.of("256", "0"),
                Arguments.of("257", "1"),
                Arguments.of("383", "127"),
                Arguments.of("384", "-128"),
                Arguments.of("2147483647", "-1")
        );
    }
}
