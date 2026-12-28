package oop.module01.theme04.step08;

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
                Arguments.of("5", """
                        5 * 1 = 5
                        5 * 2 = 10
                        5 * 3 = 15
                        5 * 4 = 20
                        5 * 5 = 25
                        5 * 6 = 30
                        5 * 7 = 35
                        5 * 8 = 40
                        5 * 9 = 45
                        5 * 10 = 50""")
        );
    }
}
