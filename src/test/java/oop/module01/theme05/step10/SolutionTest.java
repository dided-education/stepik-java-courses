package oop.module01.theme05.step10;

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
                Arguments.of("1", "#"),
                // Каждая строка длиннее предыдущей на один символ.
                Arguments.of("2", "#\n##"),
                Arguments.of("3", "#\n##\n###"),
                Arguments.of("5", "#\n##\n###\n####\n#####")
        );
    }
}
