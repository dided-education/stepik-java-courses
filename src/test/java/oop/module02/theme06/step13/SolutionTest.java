package oop.module02.theme06.step13;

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
                Arguments.of("10,20,30", "60"),
                Arguments.of("-7", "-7"),
                Arguments.of(" -5, 0, 5", "0"),
                Arguments.of("2147483647,1", "2147483648"),
                Arguments.of("1,2,3", "6")
        );
    }
}
