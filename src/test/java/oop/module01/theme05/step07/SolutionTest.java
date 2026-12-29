package oop.module01.theme05.step07;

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
                Arguments.of("20", "3 6 9 12 18"),
                // Пустой результат, первое кратное 3 и исключение кратных 15.
                Arguments.of("1", ""),
                Arguments.of("2", ""),
                Arguments.of("3", "3"),
                Arguments.of("14", "3 6 9 12"),
                Arguments.of("15", "3 6 9 12"),
                Arguments.of("18", "3 6 9 12 18"),
                Arguments.of("30", "3 6 9 12 18 21 24 27")
        );
    }
}
