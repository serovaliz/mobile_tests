package config;

import org.aeonbits.owner.Config;

@Config.LoadPolicy(Config.LoadType.MERGE)
@Config.Sources({
        "system:properties",
        "classpath:config/local.properties"
})
public interface LocalConfig extends Config {

    @Key("appium.url")
    String appiumUrl();

    @Key("device.name")
    String deviceName();

    @Key("app.package")
    String appPackage();

    @Key("app.activity")
    String appActivity();

    @Key("app.version")
    String appVersion();

    @Key("app.url")
    String appUrl();

    @Key("app.path")
    String appPath();
}