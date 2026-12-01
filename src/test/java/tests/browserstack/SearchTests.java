package tests.browserstack;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;


import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.*;
import static io.appium.java_client.AppiumBy.*;
import static io.qameta.allure.Allure.step;

public class SearchTests extends TestBase {

    @Tag("Browserstack")
    @Test
    void successfulSearchTest() {
        step("Type search", () -> {
            back();
            $(id("org.wikipedia.alpha:id/nav_tab_search")).click();
            back();
            $(id("org.wikipedia.alpha:id/search_card")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Appium");

        });
        step("Verify content found", () ->
                $$(className("android.widget.TextView"))
                        .filter(text("Appium"))
                        .shouldHave(sizeGreaterThan(0)));
    }

    @Tag("Browserstack")
    @Test
    void successfulArticleOpen() {
        step("Type search", () -> {
            back();
            $(id("org.wikipedia.alpha:id/nav_tab_search")).click();
            back();
            $(id("org.wikipedia.alpha:id/search_card")).click();
            $(id("org.wikipedia.alpha:id/search_src_text")).sendKeys("Frog");

        });
        step("Click on first item", () -> {
            $(androidUIAutomator("new UiSelector().className(\"android.view.View\").instance(2)")).click();
            $(id("org.wikipedia.alpha:id/view_page_header_image")).shouldBe(Condition.visible);
        });

    }
}