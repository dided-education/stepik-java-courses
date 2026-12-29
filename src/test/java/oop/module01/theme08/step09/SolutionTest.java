package oop.module01.theme08.step09;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import utils.ConsoleUtils;

import java.util.Set;
import java.util.stream.Stream;

public class SolutionTest {

    @ParameterizedTest
    @MethodSource("arguments")
    void testArguments(String input, Set<String> validOutputs) {
        String actual = ConsoleUtils.run(
                input,
                () -> Main.main(new String[0])
        );

        Assertions.assertTrue(validOutputs.contains(actual),
                () -> "Допустимые ответы " + validOutputs + ", получено «" + actual + "»");
    }

    static Stream<Arguments> arguments() {
        return Stream.of(
                Arguments.of("4\n1 2 10 5\n7", Set.of("2 5", "5 2")),
                // Нельзя дважды взять один элемент, но можно взять два одинаковых.
                Arguments.of("1\n3\n6", Set.of("None")),
                Arguments.of("3\n3 1 4\n6", Set.of("None")),
                Arguments.of("2\n3 3\n6", Set.of("3 3")),
                Arguments.of("2\n0 0\n0", Set.of("0 0")),
                Arguments.of("3\n-4 -2 -7\n-11", Set.of("-4 -7", "-7 -4")),
                Arguments.of("4\n1 3 5 7\n9", Set.of("None")),
                // Подходит любая пара в любом порядке.
                Arguments.of("5\n-3 0 2 3 -2\n0", Set.of("-3 3", "3 -3", "2 -2", "-2 2")),
                Arguments.of("2\n2147483647 1\n-2147483648", Set.of("None"))
        );
    }
}
