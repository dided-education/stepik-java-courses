package oop.module01.theme07.step11;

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
                Arguments.of("5\n1 2 3 4 5", "YES"),
                // Равенство разрешено. Единственная инверсия в начале, середине или конце.
                Arguments.of("1\n-1", "YES"),
                Arguments.of("2\n2 1", "NO"),
                Arguments.of("3\n0 0 0", "YES"),
                Arguments.of("5\n-3 -3 0 0 1", "YES"),
                Arguments.of("4\n2 1 3 4", "NO"),
                Arguments.of("4\n1 3 2 4", "NO"),
                Arguments.of("4\n1 2 4 3", "NO")
        );
    }
}
