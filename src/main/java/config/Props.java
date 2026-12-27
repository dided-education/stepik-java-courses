package config;

import org.aeonbits.owner.Config;
import org.aeonbits.owner.ConfigFactory;

import static org.aeonbits.owner.Config.Sources;

@Sources("classpath:props.properties")
public interface Props extends Config {

    Props props = ConfigFactory.create(Props.class);

    @Key("stepik.base.url.api")
    String stepikBaseUrlApi();

    @Key("cookie.sessionid")
    String sessionId();

    @Key("cookie.csrftoken")
    String csrfToken();
}
