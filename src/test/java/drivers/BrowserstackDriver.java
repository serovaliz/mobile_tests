package drivers;

import com.codeborne.selenide.WebDriverProvider;
import config.BrowserstackConfig;
import org.aeonbits.owner.ConfigFactory;
import org.openqa.selenium.Capabilities;
import org.openqa.selenium.MutableCapabilities;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.RemoteWebDriver;

import javax.annotation.Nonnull;
import java.net.MalformedURLException;
import java.net.URL;

public class BrowserstackDriver implements WebDriverProvider {

    private static final BrowserstackConfig config =
            ConfigFactory.create(BrowserstackConfig.class, System.getProperties());

    @Nonnull
    @Override
    public WebDriver createDriver(@Nonnull Capabilities capabilities) {
        MutableCapabilities caps = new MutableCapabilities();


        caps.setCapability("appium:app", config.app());
        caps.setCapability("appium:deviceName", config.device());
        caps.setCapability("platformName", "Android");

        // BrowserStack-специфичные параметры (внутри bstack:options)
        MutableCapabilities bstack = new MutableCapabilities();
        bstack.setCapability("userName", config.user());
        bstack.setCapability("accessKey", config.key());
        bstack.setCapability("osVersion", config.osVersion());
        bstack.setCapability("projectName", config.project());
        bstack.setCapability("buildName", config.build());
        bstack.setCapability("sessionName", config.name());

        caps.setCapability("bstack:options", bstack);

        try {
            return new RemoteWebDriver(new URL(config.url()), caps);
        } catch (MalformedURLException e) {
            throw new RuntimeException(e);
        }
    }
}