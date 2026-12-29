package oop.module01.theme03.step14;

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
                Arguments.of("50 100", "50%"),
                // Начало и конец загрузки, неполный процент и большой размер файла.
                Arguments.of("0 100", "0%"),
                Arguments.of("1 101", "0%"),
                Arguments.of("1 100", "1%"),
                Arguments.of("2 3", "66%"),
                Arguments.of("99 100", "99%"),
                Arguments.of("1 1", "100%"),
                Arguments.of("25000000 50000000", "50%")
        );
    }
}
