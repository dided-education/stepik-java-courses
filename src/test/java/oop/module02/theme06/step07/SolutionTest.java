package oop.module02.theme06.step07;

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
                Arguments.of("a@b.io", "b.io"),
                Arguments.of("user.name+tag@my.mail.example.org", "my.mail.example.org"),
                Arguments.of("bob@Example.COM", "Example.COM"),
                Arguments.of("test@gmail.com", "gmail.com")
        );
    }
}
