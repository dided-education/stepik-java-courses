package oop.module01.theme06.step01;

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
                Arguments.of("60", "2 2 3 5"),
                // Наименьшее простое, степень простого и несколько различных множителей.
                Arguments.of("2", "2"),
                Arguments.of("3", "3"),
                Arguments.of("8", "2 2 2"),
                Arguments.of("49", "7 7"),
                Arguments.of("77", "7 11"),
                Arguments.of("97", "97"),
                Arguments.of("360", "2 2 2 3 3 5")
        );
    }
}
