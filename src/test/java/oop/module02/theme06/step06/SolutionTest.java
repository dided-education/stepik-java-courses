package oop.module02.theme06.step06;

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
                Arguments.of("Тест тЕСТ", "Equal"),
                Arguments.of("abc abcd", "Different"),
                Arguments.of("Java java1", "Different"),
                Arguments.of("42 42", "Equal"),
                Arguments.of("Java JAVA", "Equal")
        );
    }
}
