package utils.generate;

import utils.parse.model.TaskInfo;

import javax.lang.model.SourceVersion;

/**
 * Формирует имя пакета по позициям раздела и урока в Stepik.
 */
public final class PackageNameResolver {

    private PackageNameResolver() {
    }

    /**
     * Нумерация разделов, уроков и шагов начинается с единицы.
     *
     * @param stepikCourse базовый Java-пакет курса, например oop или courses.java
     * @param task задание с позициями из API Stepik
     */
    public static String resolve(String stepikCourse, TaskInfo task) {
        if (stepikCourse == null || !SourceVersion.isName(stepikCourse, SourceVersion.RELEASE_17)) {
            throw new IllegalArgumentException("Для курса укажите корректное имя Java-пакета");
        }
        if (task.sectionPosition() < 1 || task.unitPosition() < 1 || task.step() < 1) {
            throw new IllegalArgumentException("Номера раздела, урока и шага должны быть положительными");
        }
        return stepikCourse
                + ".topic" + task.sectionPosition()
                + ".theme" + task.unitPosition()
                + ".step" + task.step();
    }
}
