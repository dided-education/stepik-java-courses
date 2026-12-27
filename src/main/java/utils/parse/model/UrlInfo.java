package utils.parse.model;

/**
 * Параметры, по которым можно загрузить шаг урока на Stepik.
 *
 * @param lessonId идентификатор урока из пути ссылки
 * @param unitId идентификатор привязки урока к разделу курса из параметра unit
 * @param step порядковый номер шага в уроке, начиная с 1
 */
public record UrlInfo(
        int lessonId,
        int unitId,
        int step
) {
}
