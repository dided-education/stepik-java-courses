package oop.module01.theme08.step08;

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
                Arguments.of("5\n1 5 1 6 1", "2"),
                // Нет внутренних элементов, строгий пик, равенство соседу и большие края.
                Arguments.of("1\n7", "0"),
                Arguments.of("2\n2 1", "0"),
                Arguments.of("3\n1 2 1", "1"),
                Arguments.of("3\n2 2 1", "0"),
                Arguments.of("3\n1 2 2", "0"),
                Arguments.of("4\n7 1 2 8", "0"),
                Arguments.of("5\n-5 -2 -6 -1 -4", "2"),
                Arguments.of("5\n9 9 9 9 9", "0")
        );
    }
}
