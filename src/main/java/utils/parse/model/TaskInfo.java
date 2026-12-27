package utils.parse.model;

import java.util.List;

/**
 * Задание по программированию и его место в курсе Stepik.
 *
 * @param topic номер и название раздела курса
 * @param subTopic номер раздела, позиция урока и его название, например 1.2 Арифметика
 * @param step порядковый номер шага в уроке, начиная с 1
 * @param description текст условия без HTML-разметки
 * @param tests открытые примеры ввода и вывода в порядке показа в задании
 * @param codeSample текст стартового кода с исходным форматированием или пустая строка
 */
public record TaskInfo(
        String topic,
        String subTopic,
        int step,
        String description,
        List<TestInfo> tests,
        String codeSample) {
}
