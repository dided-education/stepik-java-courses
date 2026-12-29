package oop.module01.theme05.step01;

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
                Arguments.of("0", "1"),
                // Единица, выход за пределы int и последний факториал, помещающийся в long.
                Arguments.of("1", "1"),
                Arguments.of("2", "2"),
                Arguments.of("5", "120"),
                Arguments.of("12", "479001600"),
                Arguments.of("13", "6227020800"),
                Arguments.of("20", "2432902008176640000")
        );
    }
}
