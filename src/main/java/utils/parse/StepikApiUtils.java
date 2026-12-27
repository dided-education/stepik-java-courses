package utils.parse;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.jsoup.Connection;
import org.jsoup.Jsoup;

import java.io.IOException;

import static utils.config.Props.props;

/**
 * Загружает данные из API Stepik с настройками и cookies из config.Props.
 */
public final class StepikApiUtils {

    private static final ObjectMapper MAPPER = new ObjectMapper();
    private static final int TIMEOUT_MS = 15_000;

    private StepikApiUtils() {
    }

    /**
     * Получает данные о позиции урока в разделе курса.
     *
     * @param unitId идентификатор привязки урока к разделу
     */
    public static JsonNode getUnit(int unitId) throws IOException {
        return get("units", unitId);
    }

    /**
     * Загружает раздел курса.
     *
     * @param sectionId идентификатор раздела
     */
    public static JsonNode getSection(int sectionId) throws IOException {
        return get("sections", sectionId);
    }

    /**
     * Загружает урок со списком идентификаторов его шагов.
     *
     * @param lessonId идентификатор урока
     */
    public static JsonNode getLesson(int lessonId) throws IOException {
        return get("lessons", lessonId);
    }

    /**
     * Загружает содержимое шага урока.
     *
     * @param stepId идентификатор шага из списка steps
     */
    public static JsonNode getStep(int stepId) throws IOException {
        return get("steps", stepId);
    }

    /**
     * Запрашивает объект по идентификатору. Stepik оборачивает даже один объект
     * в массив с именем ресурса, поэтому метод извлекает первый элемент.
     *
     * @param resource имя ресурса API, например lessons
     * @param id идентификатор объекта
     */
    private static JsonNode get(String resource, int id) throws IOException {

        Connection.Response response = Jsoup
                .connect(props.stepikBaseUrlApi() + resource + "/" + id)
                .cookie("sessionid", props.sessionId())
                .cookie("csrftoken", props.csrfToken())
                .header("Accept", "application/json")
                .followRedirects(false)
                .ignoreContentType(true)
                .timeout(TIMEOUT_MS)
                .execute();

        validateResponse(response);
        return MAPPER.readTree(response.body())
                .required(resource)
                .required(0);
    }

    /**
     * Проверяет HTTP-статус и тип содержимого перед разбором JSON.
     *
     * @param response ответ API Stepik
     */
    private static void validateResponse(Connection.Response response) throws IOException {
        if (response.statusCode() != 200
                || response.contentType() == null
                || !response.contentType().startsWith("application/json")) {

            throw new IOException("Некорректный ответ Stepik: " + response.statusCode());
        }
    }
}
