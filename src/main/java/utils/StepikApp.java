package utils;

import utils.generate.StepikTaskGenerator;
import utils.generate.template.MainTemplate;
import utils.generate.template.TaskTemplate;
import utils.generate.template.TestTemplate;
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
                https://stepik.org/lesson/2312382/step/13?unit=2347232
                """;

        TaskInfo taskInfo = StepikStepParser.parseStepikTask(url);
        StepikTaskGenerator generator = new StepikTaskGenerator(stepikCourse, taskInfo);

        System.out.println("Создан файл " + generator.generateMain(MainTemplate.SCANNER_REGEX, useSample));
        System.out.println("Создан файл " + generator.generateTest(TestTemplate.SOLUTION));
        System.out.println("Создан файл " + generator.generateTaskMd(TaskTemplate.MARKDOWN));
    }
}
