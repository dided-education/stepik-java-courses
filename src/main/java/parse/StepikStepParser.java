package parse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import parse.model.TaskInfo;
import parse.model.TestInfo;
import parse.model.UrlInfo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static config.Props.props;

public class StepikStepParser {

    private static final ObjectMapper MAPPER = new ObjectMapper();

    public static void main(String[] args) throws IOException {
        TaskInfo task = parseStepikTask(2223454, 2256591, 7);

        System.out.println(task.topic());
        System.out.println(task.subTopic());
        System.out.println(task.step());
        System.out.println(task.description());

        for (TestInfo test : task.tests()) {
            System.out.println("Input: " + test.input());
            System.out.println("Output: " + test.output());
        }

        System.out.println(task.codeSample());
    }

    public static TaskInfo parseStepikTask(String url) throws IOException {
        return parseStepikTask(StepikStepUrlParser.parse(url));
    }

    public static TaskInfo parseStepikTask(
            int lessonId,
            int unitId,
            int step
    ) throws IOException {
        return parseStepikTask(new UrlInfo(lessonId, unitId, step));
    }

    public static TaskInfo parseStepikTask(UrlInfo urlInfo) throws IOException {

        JsonNode unit = get("units", urlInfo.unitId());

        JsonNode section = get(
                "sections",
                unit.required("section").asInt()
        );

        JsonNode lesson = get("lessons", urlInfo.lessonId());

        JsonNode steps = lesson.required("steps");

        if (urlInfo.step() < 1 || urlInfo.step() > steps.size()) {
            throw new IllegalArgumentException(
                    "Недопустимый номер шага: " + urlInfo.step()
            );
        }

        int stepId = steps.get(urlInfo.step() - 1).asInt();

        JsonNode stepNode = get("steps", stepId);
        JsonNode block = stepNode.required("block");
        JsonNode options = block.required("options");

        String topic = parseTopic(section);
        String subTopic = parseSubTopic(section, unit, lesson);
        String description = parseDescription(block);
        List<TestInfo> tests = parseTests(options);
        String codeSample = parseCodeSample(options);

        return new TaskInfo(
                topic,
                subTopic,
                urlInfo.step(),
                description,
                tests,
                codeSample
        );
    }

    private static JsonNode get(String resource, int id)
            throws IOException {

        Connection.Response response = Jsoup
                .connect(props.stepikBaseUrlApi() + resource + "/" + id)
                .cookie("sessionid", props.sessionId())
                .cookie("csrftoken", props.csrfToken())
                .header("Accept", "application/json")
                .followRedirects(false)
                .ignoreContentType(true)
                .timeout(15_000)
                .execute();

        if (response.statusCode() != 200
                || response.contentType() == null
                || !response.contentType().startsWith("application/json")) {

            throw new IOException("Некорректный ответ Stepik: " + response.statusCode());
        }

        return MAPPER.readTree(response.body())
                .required(resource)
                .required(0);
    }

    private static String parseTopic(JsonNode section) {
        int position = section.required("position").asInt();
        String title = section.required("title").asText();

        return position + " " + title;
    }

    private static String parseSubTopic(
            JsonNode section,
            JsonNode unit,
            JsonNode lesson
    ) {
        int sectionPosition = section.required("position").asInt();
        int unitPosition = unit.required("position").asInt();
        String title = lesson.required("title").asText();

        return "%d.%d %s".formatted(
                sectionPosition,
                unitPosition,
                title
        );
    }

    private static String parseDescription(JsonNode block) {
        String html = block.required("text").asText();

        Document document = Jsoup.parseBodyFragment(html);
        return document.body().text();
    }

    private static List<TestInfo> parseTests(JsonNode options) {
        List<TestInfo> tests = new ArrayList<>();

        JsonNode samples = options.required("samples");

        for (JsonNode sample : samples) {
            String input = sample.required(0)
                    .asText()
                    .stripTrailing();

            String output = sample.required(1)
                    .asText()
                    .stripTrailing();

            tests.add(new TestInfo(input, output));
        }

        return List.copyOf(tests);
    }

    private static String parseCodeSample(JsonNode options) {
        return options.required("code_templates")
                .required("java11")
                .asText();
    }
}