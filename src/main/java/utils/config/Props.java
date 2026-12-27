package utils.config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.ConfigFactory;

import static org.aeonbits.owner.Config.Sources;

/**
 * Настройки доступа к API Stepik. OWNER читает их из файла
 * props.properties в пути классов.
 * Значения cookies следует хранить в секрете.
 */
@Sources("classpath:props.properties")
public interface Props extends Config {

    /**
     * Общий экземпляр настроек для запросов к Stepik.
     */
    Props props = ConfigFactory.create(Props.class);

    /**
     * Возвращает базовый URL API Stepik с завершающим слешем.
     */
    @Key("stepik.base.url.api")
    String stepikBaseUrlApi();

    /**
     * Возвращает идентификатор сеанса пользователя Stepik.
     */
    @Key("cookie.sessionid")
    String sessionId();

    /**
     * Возвращает CSRF-токен из cookies Stepik.
     */
    @Key("cookie.csrftoken")
    String csrfToken();
}
