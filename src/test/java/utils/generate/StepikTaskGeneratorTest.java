package utils.generate;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;
import utils.generate.template.MainTemplate;
import utils.generate.template.TaskTemplate;
import utils.generate.template.TestTemplate;
import utils.parse.model.TaskInfo;
import utils.parse.model.TestInfo;

import java.io.IOException;
import java.nio.file.FileAlreadyExistsException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StepikTaskGeneratorTest {

    @TempDir
    Path root;

    private StepikTaskGenerator generator(String sample) {
        TaskInfo task = new TaskInfo("Основы", "Строки", 2, 6, 3, "Найдите символ",
                List.of(new TestInfo("banana\na", "1")), sample);
        return new StepikTaskGenerator(root, "oop", task);
    }

    @Test
    void generatesEachFileIndependently() throws IOException {
        var generator = generator("не Java");
        Path mainDir = root.resolve("src/main/java/oop/module02/theme06/step03");

        Path test = generator.generateTest(TestTemplate.SOLUTION);
        assertEquals(root.resolve("src/test/java/oop/module02/theme06/step03/SolutionTest.java"), test);
        assertTrue(Files.readString(test).contains("Arguments.of(\"banana\\na\", \"1\")"));
        assertFalse(Files.exists(mainDir));

        Path markdown = generator.generateTaskMd(TaskTemplate.MARKDOWN);
        assertEquals(mainDir.resolve("Task.md"), markdown);
        assertTrue(Files.readString(markdown).contains("Найдите символ"));
        assertFalse(Files.exists(mainDir.resolve("Main.java")));

        Path main = generator.generateMain(MainTemplate.SCANNER, false);
        assertEquals(mainDir.resolve("Main.java"), main);
        assertTrue(Files.readString(main).contains("new Scanner("));
        assertFalse(Files.readString(main).contains("Pattern.compile"));
    }

    @Test
    void regexTemplateFallsBackToSkeletonAndProtectsExistingMain() throws IOException {
        var generator = generator("");
        Path main = generator.generateMain(MainTemplate.SCANNER_REGEX, true);
        String content = Files.readString(main);
        assertTrue(content.contains("Pattern.compile"));
        assertThrows(FileAlreadyExistsException.class,
                () -> generator.generateMain(MainTemplate.SCANNER, false));
        assertEquals(content, Files.readString(main));
    }

    @ParameterizedTest
    @EnumSource(MainTemplate.class)
    void usesStepikSampleForEitherMainTemplate(MainTemplate template) throws IOException {
        String sample = "public class Main { public static void main(String[] args) {} }";
        Path main = generator(sample).generateMain(template, true);
        assertEquals("package oop.module02.theme06.step03;\n\n" + sample, Files.readString(main));
    }

    @Test
    void rejectsInvalidJavaSampleBeforeWriting() {
        var generator = generator("не Java");
        assertThrows(IllegalArgumentException.class, () -> generator.generateMain(MainTemplate.SCANNER, true));
        assertFalse(Files.exists(root.resolve("src")));
    }
}
