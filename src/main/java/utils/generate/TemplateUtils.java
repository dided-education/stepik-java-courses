package utils.generate;

import freemarker.core.InvalidReferenceException;
import freemarker.template.Configuration;
import freemarker.template.TemplateException;
import freemarker.template.TemplateExceptionHandler;
import utils.generate.template.Template;

import java.io.IOException;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/**
 * Формирует текст файлов по шаблонам FreeMarker из каталога ресурсов templates.
 */
public final class TemplateUtils {

    private static final Configuration CONFIG = new Configuration(Configuration.VERSION_2_3_35);

    static {
        CONFIG.setClassForTemplateLoading(TemplateUtils.class, "/templates");
        CONFIG.setDefaultEncoding(StandardCharsets.UTF_8.name());
        CONFIG.setLocalizedLookup(false);
        CONFIG.setTemplateExceptionHandler(TemplateExceptionHandler.RETHROW_HANDLER);
        CONFIG.setLogTemplateExceptions(false);
    }

    private TemplateUtils() {
    }

    /**
     * Заполняет шаблон данными, сохраняя исходный текст внутри значений.
     *
     * @param template шаблон генерируемого файла
     * @param variables переменные, доступные в шаблоне
     */
    public static String render(Template template, Map<String, ?> variables) throws IOException {
        String templateName = template.templateName();
        StringWriter writer = new StringWriter();
        try {
            CONFIG.getTemplate(templateName).process(variables, writer);
            return writer.toString();
        } catch (InvalidReferenceException e) {
            throw new IllegalArgumentException(
                    "Не задана переменная " + e.getBlamedExpressionString() + " в шаблоне " + templateName, e
            );
        } catch (TemplateException e) {
            throw new IOException("Ошибка обработки шаблона " + templateName, e);
        }
    }
}
