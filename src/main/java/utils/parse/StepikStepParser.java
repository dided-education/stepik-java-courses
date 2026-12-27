package utils.parse;

import com.fasterxml.jackson.databind.JsonNode;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import utils.parse.model.TaskInfo;
import utils.parse.model.TestInfo;
import utils.parse.model.UrlInfo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Формирует задание по программированию из данных Stepik.
 */
public class StepikStepParser {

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

    /**
     * Загружает задание по ссылке на шаг урока.
     *
     * @param url ссылка на шаг Stepik с параметром unit
     */
    public static TaskInfo parseStepikTask(String url) throws IOException {
        return parseStepikTask(StepikStepUrlParser.parse(url));
    }

    /**
     * Загружает задание по идентификаторам урока и его привязки к разделу.
     *
     * @param lessonId идентификатор урока
     * @param unitId идентификатор привязки этого урока к разделу курса
     * @param step порядковый номер шага в уроке, начиная с 1
     */
    public static TaskInfo parseStepikTask(
            int lessonId,
            int unitId,
            int step
    ) throws IOException {
        return parseStepikTask(new UrlInfo(lessonId, unitId, step));
    }

    /**
     * Загружает раздел и урок, затем находит идентификатор шага по его номеру
     * в списке шагов урока. Например, седьмому шагу соответствует индекс 6.
     * Параметры unitId и lessonId должны относиться к одному уроку.
     * Парсер не проверяет их соответствие.
     *
     * @param urlInfo параметры шага урока
     */
    public static TaskInfo parseStepikTask(UrlInfo urlInfo) throws IOException {

        JsonNode unit = StepikApiUtils.getUnit(urlInfo.unitId());
        JsonNode section = StepikApiUtils.getSection(unit.required("section").asInt());
        JsonNode lesson = StepikApiUtils.getLesson(urlInfo.lessonId());

        JsonNode steps = lesson.required("steps");

        if (urlInfo.step() < 1 || urlInfo.step() > steps.size()) {
            throw new IllegalArgumentException(
                    "Недопустимый номер шага: " + urlInfo.step()
            );
        }

        int stepId = steps.get(urlInfo.step() - 1).asInt();

        JsonNode stepNode = StepikApiUtils.getStep(stepId);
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

    /**
     * Формирует заголовок раздела курса.
     *
     * @param section данные раздела из API
     */
    private static String parseTopic(JsonNode section) {
        int position = section.required("position").asInt();
        String title = section.required("title").asText();

        return position + " " + title;
    }

    /**
     * Формирует заголовок урока с его номером внутри раздела.
     *
     * @param section данные раздела с его порядковым номером
     * @param unit данные о позиции урока в разделе
     * @param lesson данные урока с его названием
     */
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

    /**
     * Извлекает текст условия из HTML и нормализует пробельные символы.
     *
     * @param block содержимое шага из поля block
     */
    private static String parseDescription(JsonNode block) {
        String html = block.required("text").asText();

        Document document = Jsoup.parseBodyFragment(html);
        return document.body().text();
    }

    /**
     * Читает открытые примеры из массива samples. В каждой паре
     * первым идёт ввод, вторым — ожидаемый вывод. Конечные пробельные символы
     * удаляются, переводы строк внутри данных сохраняются.
     *
     * @param options параметры задания из поля block.options
     */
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

    /**
     * Копирует первый непустой шаблон в порядке ответа Stepik, сохраняя форматирование.
     * Если шаблонов нет, возвращает пустую строку.
     *
     * @param options параметры задания из поля block.options
     */
    private static String parseCodeSample(JsonNode options) {
        JsonNode templates = options.path("code_templates");
        if (templates.isTextual()) {
            return templates.textValue();
        }

        for (JsonNode template : templates) {
            if (template.isTextual() && !template.textValue().isBlank()) {
                return template.textValue();
            }
        }
        return "";
    }
}
