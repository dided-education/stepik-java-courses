package utils.parse;

import utils.parse.model.UrlInfo;

import java.net.URI;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Извлекает параметры шага из ссылки Stepik без обращения к сети.
 */
public final class StepikStepUrlParser {

    /** Первая группа извлекает идентификатор урока, вторая — номер шага. */
    private static final Pattern STEP_PATTERN =
            Pattern.compile("/lesson/(\\d+)/step/(\\d+)/?");

    /** Находит числовой параметр unit в любой позиции строки запроса. */
    private static final Pattern UNIT_PATTERN =
            Pattern.compile("(?:^|&)unit=(\\d+)(?:&|$)");

    /** Для разбора ссылок достаточно статического метода parse(String). */
    private StepikStepUrlParser() {
    }

    /**
     * Разбирает ссылку на шаг урока.
     *
     * @param url ссылка на шаг на домене stepik.org с параметром unit
     */
    public static UrlInfo parse(String url) {
        URI uri = URI.create(url.strip());

        if (!"stepik.org".equalsIgnoreCase(uri.getHost())) {
            throw new IllegalArgumentException(
                    "Некорректная ссылка Stepik: " + url
            );
        }

        Matcher stepMatcher = STEP_PATTERN.matcher(uri.getPath());

        if (!stepMatcher.matches()) {
            throw new IllegalArgumentException(
                    "Не найден идентификатор урока или номер шага"
            );
        }

        String query = uri.getQuery();

        if (query == null) {
            throw new IllegalArgumentException(
                    "Отсутствуют параметры ссылки"
            );
        }

        Matcher unitMatcher = UNIT_PATTERN.matcher(query);

        if (!unitMatcher.find()) {
            throw new IllegalArgumentException(
                    "Не найден параметр unit"
            );
        }

        int lessonId = Integer.parseInt(stepMatcher.group(1));
        int step = Integer.parseInt(stepMatcher.group(2));
        int unitId = Integer.parseInt(unitMatcher.group(1));

        return new UrlInfo(lessonId, unitId, step);
    }
}
