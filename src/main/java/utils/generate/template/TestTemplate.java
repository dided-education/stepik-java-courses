package utils.generate.template;

/** Шаблоны тестов решения. */
public enum TestTemplate implements Template {
    SOLUTION("SolutionTest.java.ftl", "SolutionTest.java");

    private final String templateName;
    private final String outputName;

    TestTemplate(String templateName, String outputName) {
        this.templateName = templateName;
        this.outputName = outputName;
    }

    @Override
    public String templateName() {
        return templateName;
    }

    @Override
    public String outputName() {
        return outputName;
    }

    @Override
    public String sourceDirectory() {
        return "src/test/java";
    }
}
