package oop.module01.theme03.step05;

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
                Arguments.of("A", "B"),
                // Переходы из цифр и букв в знаки, соседние символы кириллицы.
                Arguments.of("/", "0"),
                Arguments.of("9", ":"),
                Arguments.of("Z", "["),
                Arguments.of("z", "{"),
                Arguments.of("А", "Б"),
                Arguments.of("Я", "а")
        );
    }
}
