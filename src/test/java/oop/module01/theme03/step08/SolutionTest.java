package oop.module01.theme03.step08;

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
                Arguments.of("5", "78"),
                // Нулевой радиус, отбрасывание дробной части и предел преобразования к int.
                Arguments.of("0", "0"),
                Arguments.of("1", "3"),
                Arguments.of("2", "12"),
                Arguments.of("3", "28"),
                Arguments.of("26145", "2147470294"),
                Arguments.of("26146", "2147483647")
        );
    }
}
