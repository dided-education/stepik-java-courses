package ${packageName};

<#if codeSample != "">
${codeSample}<#rt>
<#else>
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8);
        // TODO: решить задачу
    }
}
</#if>
