package utils.generate.template;

/** Шаблоны описания задания. */
public enum TaskTemplate implements Template {
    MARKDOWN("Task.md.ftl", "Task.md");

    private final String templateName;
    private final String outputName;

    TaskTemplate(String templateName, String outputName) {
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
        return "src/main/java";
    }
}
