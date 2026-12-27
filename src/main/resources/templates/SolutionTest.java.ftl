package ${packageName};

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import utils.ConsoleUtils;

import java.util.stream.Stream;

<#if !task.tests?has_content>
@org.junit.jupiter.api.Disabled("В Stepik нет открытых примеров")
</#if>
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
        <#list task.tests as test>
            <#assign expected = test.output?replace("\r\n", "\n")?replace(r"\p{javaWhitespace}+\z", "", "r")>
                Arguments.of("${test.input?j_string}", "${expected?j_string}")<#sep>,</#sep>
        </#list>
        );
    }
}
