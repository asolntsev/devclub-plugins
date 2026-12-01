package eu.devclub.plugins;

import static com.codeborne.selenide.CollectionCondition.sizeGreaterThan;
import static com.codeborne.selenide.CollectionCondition.sizeLessThan;
import static com.codeborne.selenide.Condition.cssClass;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;
import org.junit.jupiter.api.Test;

public class SelenideDemo {
  @Test
  void searchJavaPlugins() {
    open("https://selenide.org");
    $(".site-footer").find(byText("Who uses Selenide")).click();

    $$("#user-tags a").shouldHave(sizeGreaterThan(8));
    tag("all").shouldHave(cssClass("is-active"));
    visibleUsers().shouldHave(sizeGreaterThan(80));

    tag("ukraine").click();
    visibleUsers().shouldHave(sizeLessThan(80));

    tag("healthcare").click();
    visibleUsers().shouldHave(sizeLessThan(20));

    tag("all").click();
    visibleUsers().shouldHave(sizeGreaterThan(80));
  }

  private static SelenideElement tag(String name) {
    return $("#user-tags a[data-tag='" + name + "']");
  }

  private static ElementsCollection visibleUsers() {
    return $$("#selenide-users .user-card:not([hidden])");
  }
}
