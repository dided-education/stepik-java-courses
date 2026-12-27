package utils.generate;

/**
 * Файлы шаблонов в каталоге ресурсов templates.
 */
public enum Template {
    MAIN("Main.java.ftl"),
    SOLUTION_TEST("SolutionTest.java.ftl"),
    TASK("Task.md.ftl");

    private final String fileName;

    Template(String fileName) {
        this.fileName = fileName;
    }

    public String fileName() {
        return fileName;
    }
}
