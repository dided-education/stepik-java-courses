package oop.module01.theme08.step05;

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
                Arguments.of("3", "1 2 3\n2 4 6\n3 6 9"),
                // Одна ячейка, первая строка с разделителем и двузначные произведения.
                Arguments.of("1", "1"),
                Arguments.of("2", "1 2\n2 4"),
                Arguments.of("4", "1 2 3 4\n2 4 6 8\n3 6 9 12\n4 8 12 16")
        );
    }
}
