package examples;

import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.SelenideElement;
import com.codeborne.selenide.selector.ByText;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class Hover {

    @Test

    void colorHoverCheck(){

        open("https://jobsearch.az/vacancies");
        Configuration.holdBrowserOpen = true;

        $(byText("Kateqoriyalar")).hover();

        SelenideElement cat = $(byText("Kateqoriyalar"));
        String before = cat.getCssValue("background-color");
        cat.hover();
        String after = cat.getCssValue("background-color");

        Assertions.assertNotEquals(before, after);

    }

}
