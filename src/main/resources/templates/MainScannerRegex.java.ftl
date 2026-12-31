package ${packageName};

<#if codeSample != "">
${codeSample}<#rt>
<#else>
import java.nio.charset.StandardCharsets;
import java.util.Locale;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, StandardCharsets.UTF_8)
                .useLocale(Locale.US);

        String text = scanner.nextLine();
        Pattern pattern = Pattern.compile("regex");
        Matcher matcher = pattern.matcher(text);

        System.out.println(matcher.matches());
    }
}
</#if>
