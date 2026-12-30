package oop.module02.theme06.step12;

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
                Arguments.of("a b c", "A B C"),
                Arguments.of("это мой дом", "Это Мой Дом"),
                Arguments.of("Java  and SQL", "Java  And SQL"),
                Arguments.of("one\ttwo three", "One\tTwo Three"),
                Arguments.of("java is fun", "Java Is Fun")
        );
    }
}
