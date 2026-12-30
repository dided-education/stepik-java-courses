package oop.module02.theme06.step08;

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
                Arguments.of("aeiiae", "******"),
                Arguments.of("AEI ou", "AEI ou"),
                Arguments.of("a nice day", "* n*c* d*y"),
                Arguments.of("\n", ""),
                Arguments.of("apple", "*ppl*")
        );
    }
}
