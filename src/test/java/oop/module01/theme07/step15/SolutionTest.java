package oop.module01.theme07.step15;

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
                Arguments.of("5\n1 2 3 2 1", "YES"),
                Arguments.of("4\n1 2 3 4", "NO"),
                Arguments.of("4\n1 2 2 1", "YES"),
                // Один элемент, пары и несовпадение только внутри или только снаружи.
                Arguments.of("1\n8", "YES"),
                Arguments.of("2\n0 0", "YES"),
                Arguments.of("2\n1 2", "NO"),
                Arguments.of("4\n1 2 3 1", "NO"),
                Arguments.of("5\n-1 0 9 0 -1", "YES"),
                Arguments.of("5\n1 2 3 2 4", "NO"),
                Arguments.of("5\n1 2 3 4 1", "NO")
        );
    }
}
