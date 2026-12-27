package utils.parse.model;

import java.util.List;

/**
 * Задание по программированию и его место в курсе Stepik.
 *
 * @param module номер и название модуля курса
 * @param subTopic номер раздела, позиция урока и его название, например 1.2 Арифметика
 * @param sectionPosition номер раздела в курсе из поля section.position
 * @param unitPosition номер урока в разделе из поля unit.position
 * @param step порядковый номер шага в уроке, начиная с 1
 * @param description текст условия без HTML-разметки
 * @param tests открытые примеры ввода и вывода в порядке показа в задании
 * @param codeSample текст стартового кода с исходным форматированием или пустая строка
 */
public record TaskInfo(
        String module,
        String subTopic,
        int sectionPosition,
        int unitPosition,
        int step,
        String description,
        List<TestInfo> tests,
        String codeSample) {
}
