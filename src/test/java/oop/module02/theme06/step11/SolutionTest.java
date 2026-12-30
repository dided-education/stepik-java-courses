package oop.module02.theme06.step11;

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
                Arguments.of("\n", ""),
                Arguments.of("A", "A"),
                Arguments.of("AB", "A"),
                Arguments.of("abcdef", "ace"),
                Arguments.of("а б в", "абв"),
                Arguments.of("ABCDE", "ACE")
        );
    }
}
