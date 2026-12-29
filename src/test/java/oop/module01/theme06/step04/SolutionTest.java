package oop.module01.theme06.step04;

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
                Arguments.of("10", "9"),
                // При N = 1 единственный кандидат — 1. Для 18 и 19 длины равны, выбираем 18.
                Arguments.of("1", "1"),
                Arguments.of("2", "2"),
                Arguments.of("3", "3"),
                Arguments.of("4", "3"),
                Arguments.of("18", "18"),
                Arguments.of("19", "18"),
                Arguments.of("26", "25"),
                Arguments.of("27", "27"),
                Arguments.of("100", "97")
        );
    }
}
