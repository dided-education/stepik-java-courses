package utils.generate;

import utils.parse.model.TaskInfo;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

import static java.nio.file.StandardOpenOption.CREATE_NEW;

/**
 * Создаёт Main.java, SolutionTest.java и Task.md для одного задания Stepik.
 * Существующие файлы остаются без изменений.
 */
public final class StepikTaskGenerator {

    private StepikTaskGenerator() {
    }

    /**
     * Создаёт файлы в текущем проекте с выбранной заготовкой Main.java.
     *
     * @param stepikCourse базовый Java-пакет курса
     * @param task         данные одного задания Stepik
     * @param useSample    true для кода из Stepik, false для заготовки со Scanner
     */
    public static void generate(String stepikCourse, TaskInfo task, boolean useSample) throws IOException {
        generate(Path.of("."), stepikCourse, task, useSample);
    }

    /**
     * Формирует все три файла до начала записи. Если стартовый код отключён
     * или отсутствует, Main.java получает стандартную заготовку со Scanner.
     *
     * @param root         корневой каталог Maven-проекта
     * @param stepikCourse базовый Java-пакет курса
     * @param task         данные одного задания Stepik
     * @param useSample    использовать стартовый код из task.codeSample()
     */
    public static void generate(Path root, String stepikCourse, TaskInfo task, boolean useSample)
            throws IOException {
        String pkg = PackageNameResolver.resolve(stepikCourse, task);
        String folder = pkg.replace('.', '/');
        Path mainDir = root.resolve("src/main/java").resolve(folder);
        Path testDir = root.resolve("src/test/java").resolve(folder);

        Path main = mainDir.resolve("Main.java");
        Path test = testDir.resolve("SolutionTest.java");
        Path markdown = mainDir.resolve("Task.md");

        for (Path file : List.of(main, test, markdown)) {
            if (Files.exists(file)) {
                throw new FileAlreadyExistsException(file.toString());
            }
        }

        Map<String, Object> model = Map.of(
                "packageName", pkg,
                "task", task,
                "codeSample", useSample ? prepareCodeSample(task.codeSample()) : ""
        );
        String source = TemplateUtils.render(Template.MAIN, model);
        String tests = TemplateUtils.render(Template.SOLUTION_TEST, model);
        String description = TemplateUtils.render(Template.TASK, model);

        Files.createDirectories(mainDir);
        Files.createDirectories(testDir);
        Files.writeString(main, source, CREATE_NEW);
        Files.writeString(test, tests, CREATE_NEW);
        Files.writeString(markdown, description, CREATE_NEW);
    }

    /**
     * Удаляет прежнее объявление пакета и проверяет точку входа Java.
     *
     * @param sample стартовый код из Stepik
     */
    private static String prepareCodeSample(String sample) {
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
