package utils;

import utils.generate.PackageNameResolver;
import utils.generate.StepikTaskGenerator;
import utils.parse.StepikStepParser;
import utils.parse.model.TaskInfo;

import java.io.IOException;

/**
 * Создаёт Main.java, SolutionTest.java и Task.md по ссылке на шаг Stepik.
 * Запускается из корневого каталога проекта.
 */
public final class StepikApp {

    public static void main(String[] args) throws IOException {
        String stepikCourse = "oop";
        boolean useSample = false;
        String url = """
                https://stepik.org/lesson/2223454/step/14?unit=2256591
                """;

        TaskInfo task = StepikStepParser.parseStepikTask(url);
        StepikTaskGenerator.generate(stepikCourse, task, useSample);

        System.out.println("Пакет: " + PackageNameResolver.resolve(stepikCourse, task));
        System.out.println("Созданы Main.java, SolutionTest.java и Task.md");
    }
}
