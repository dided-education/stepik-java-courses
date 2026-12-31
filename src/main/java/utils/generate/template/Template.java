package utils.generate.template;

import java.nio.file.Path;

/** Описывает шаблон FreeMarker и расположение создаваемого файла. */
public interface Template {

    /** Имя файла в каталоге ресурсов templates. */
    String templateName();

    /** Имя файла, который будет создан в пакете задания. */
    String outputName();

    /** Каталог исходных файлов относительно корня проекта. */
    String sourceDirectory();

    /**
     * Определяет путь к создаваемому файлу.
     *
     * @param root корневой каталог проекта
     * @param packageName имя Java-пакета задания
     */
    default Path outputPath(Path root, String packageName) {
        return root.resolve(sourceDirectory())
                .resolve(packageName.replace('.', '/'))
                .resolve(outputName());
    }
}
