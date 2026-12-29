package oop.module01.theme05.step16;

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
                Arguments.of("123123", "YES"),
                // Края шестизначного диапазона и разница сумм на единицу в обе стороны.
                Arguments.of("100000", "NO"),
                Arguments.of("100001", "YES"),
                Arguments.of("100002", "NO"),
                Arguments.of("123321", "YES"),
                Arguments.of("123005", "NO"),
                Arguments.of("999998", "NO"),
                Arguments.of("999999", "YES")
        );
    }
}
