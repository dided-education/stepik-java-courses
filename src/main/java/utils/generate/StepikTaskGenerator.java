package utils.generate;

import utils.generate.template.MainTemplate;
import utils.generate.template.TaskTemplate;
import utils.generate.template.Template;
import utils.generate.template.TestTemplate;
import utils.parse.model.TaskInfo;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.regex.Pattern;

import static java.nio.file.StandardOpenOption.CREATE_NEW;

/**
 * Генерирует файлы одного задания Stepik по отдельности.
 * Каждый вызов создаёт только запрошенный файл и сохраняет существующие файлы.
 */
public final class StepikTaskGenerator {

    private final Path root;
    private final String packageName;
    private final TaskInfo task;

    /**
     * Создаёт генератор для текущего каталога.
     *
     * @param stepikCourse базовый Java-пакет курса
     * @param task данные задания
     */
    public StepikTaskGenerator(String stepikCourse, TaskInfo task) {
        this(Path.of("."), stepikCourse, task);
    }

    /**
     * Создаёт генератор для указанного проекта.
     *
     * @param root корневой каталог Maven-проекта
     * @param stepikCourse базовый Java-пакет курса
     * @param task данные задания
     */
    public StepikTaskGenerator(Path root, String stepikCourse, TaskInfo task) {
        this.root = root;
        this.packageName = PackageNameResolver.resolve(stepikCourse, task);
        this.task = task;
    }

    /**
     * Создаёт Main.java и возвращает путь к нему.
     *
     * @param template шаблон основного класса
     * @param useSample использовать стартовый код Stepik, если он есть
     */
    public Path generateMain(MainTemplate template, boolean useSample) throws IOException {
        return write(template, useSample ? prepareCodeSample(task.codeSample()) : "");
    }

    /**
     * Создаёт SolutionTest.java по примерам из задания и возвращает путь к нему.
     *
     * @param template шаблон тестового класса
     */
    public Path generateTest(TestTemplate template) throws IOException {
        return write(template, "");
    }

    /**
     * Создаёт Task.md с условием и примерами и возвращает путь к нему.
     *
     * @param template шаблон описания задания
     */
    public Path generateTaskMd(TaskTemplate template) throws IOException {
        return write(template, "");
    }

    private Path write(Template template, String codeSample) throws IOException {
        Path file = template.outputPath(root, packageName);
        if (Files.exists(file)) {
            throw new FileAlreadyExistsException(file.toString());
        }

        String content = TemplateUtils.render(template, Map.of(
                "packageName", packageName,
                "task", task,
                "codeSample", codeSample
        ));
        Files.createDirectories(file.getParent());
        return Files.writeString(file, content, CREATE_NEW);
    }

    /**
     * Удаляет прежнее объявление пакета и проверяет точку входа Java.
     *
     * @param sample стартовый код из Stepik
     */
    private String prepareCodeSample(String sample) {
        if (sample == null || sample.isBlank()) {
            return "";
        }

        sample = sample.replaceFirst("(?m)^\\h*package\\s+[\\w.]+\\s*;\\h*\\R?", "");
        if (!Pattern.compile("\\bclass\\s+Main\\b").matcher(sample).find()
                || !Pattern.compile("\\bvoid\\s+main\\s*\\(").matcher(sample).find()) {
            throw new IllegalArgumentException(
                    "Ожидается Java-шаблон с классом Main и методом main. Проверьте codeSample."
            );
        }
        return sample;
    }
}
