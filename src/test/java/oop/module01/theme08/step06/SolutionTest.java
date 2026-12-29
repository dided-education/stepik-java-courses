package oop.module01.theme08.step06;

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
                Arguments.of("5\n1 2 3 2 1\n2", "3"),
                // Нет совпадений, единственный элемент, первый и последний индексы, повторы.
                Arguments.of("1\n7\n7", "0"),
                Arguments.of("1\n7\n0", "-1"),
                Arguments.of("3\n5 6 7\n5", "0"),
                Arguments.of("4\n1 2 3 4\n4", "3"),
                Arguments.of("4\n-1 0 -1 2\n-1", "2"),
                Arguments.of("3\n0 0 0\n0", "2"),
                Arguments.of("4\n2 3 4 5\n1", "-1")
        );
    }
}
