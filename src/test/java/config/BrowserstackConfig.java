package config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "classpath:config/browserstack.properties"
})
public interface BrowserstackConfig extends Config {

    @Key("browserstack.user")
    String user();

    @Key("browserstack.key")
    String key();

    @Key("browserstack.url")
    String url();

    @Key("browserstack.app")
    String app();

    @Key("browserstack.device")
    String device();

    @Key("browserstack.os_version")
    String osVersion();

    @Key("browserstack.project")
    String project();

    @Key("browserstack.build")
    String build();

    @Key("browserstack.name")
    String name();

    @Key("browserstack.api.url")
    String apiUrl();
}