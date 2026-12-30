package oop.module02.theme06.step15;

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
                Arguments.of("a", "1"),
                Arguments.of("first a b", "5"),
                Arguments.of("a длинное слово", "7"),
                Arguments.of("  one    two\tcat  ", "3"),
                Arguments.of("a b last", "4"),
                Arguments.of("Java is great", "5")
        );
    }
}
