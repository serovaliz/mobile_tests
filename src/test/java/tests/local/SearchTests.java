package tests.local;


import io.qameta.allure.Owner;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static io.appium.java_client.AppiumBy.*;
import static io.qameta.allure.Allure.step;

public class SearchTests extends TestBase {

    @Tag("Local")
    @Owner("serovaliz")
    @DisplayName("Поиск в приложении Wikipedia")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void successfulSearchTest() {
        step("Type search", () -> {
            back();
            $(id("org.wikipedia.alpha:id/nav_tab_search")).click();
            $(id("org.wikipedia.alpha:id/search_card")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Appium");

        });
        step("Verify content found", () ->
                $$(className("android.widget.TextView"))
                        .filter(text("Appium"))
                        .shouldHave(sizeGreaterThan(0)));
    }

    @Tag("Local")
    @Owner("serovaliz")
    @DisplayName("Проверка прохождения онбординга и поиска статьи 'Appium'")
    @Severity(SeverityLevel.NORMAL)
    @Test
    void successfulOnboardingScreenSearchTest() {
        step("Steps to skip onboarding screen", () -> {
            $("android.widget.TextView").shouldHave(text("All the world's knowledge"));
            $(accessibilityId("Forward")).click();
            $("android.widget.TextView").shouldHave(text("Data & Privacy"));
            $(accessibilityId("Forward")).click();
            $("android.widget.TextView").shouldHave(text("Read in more than 300 languages"));
            $(accessibilityId("Forward")).click();
            $("android.widget.TextView").shouldHave(text("Follow your curiosity"));
            $(androidUIAutomator("new UiSelector().text(\"Skip\")")).click();

        });
        step("Type search", () -> {
            $(id("org.wikipedia.alpha:id/nav_tab_search")).click();
            $(id("org.wikipedia.alpha:id/search_card")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Appium");

        });
        step("Verify content found", () -> {
            $$(className("android.widget.TextView"))
                    .filter(text("Appium"))
                    .shouldHave(sizeGreaterThan(0));
            });
    }
}