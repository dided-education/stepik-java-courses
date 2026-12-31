package utils.generate.template;

/** Шаблоны основного класса решения. */
public enum MainTemplate implements Template {
    SCANNER("MainScanner.java.ftl", "Main.java"),
    SCANNER_REGEX("MainScannerRegex.java.ftl", "Main.java");

    private final String templateName;
    private final String outputName;

    MainTemplate(String templateName, String outputName) {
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
