package oop.module01.theme02.step11;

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
                Arguments.of("42", "24"),
                Arguments.of("80", "8"),
                // Оба края диапазона, одинаковые цифры и ноль в разряде единиц.
                Arguments.of("10", "1"),
                Arguments.of("11", "11"),
                Arguments.of("19", "91"),
                Arguments.of("90", "9"),
                Arguments.of("98", "89"),
                Arguments.of("99", "99")
        );
    }
}
