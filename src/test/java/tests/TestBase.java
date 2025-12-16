package tests;

import Pages.RegistrationPage;
import com.codeborne.selenide.Configuration;
import data.BirthDate;
import data.TestDataFactory;
import org.junit.jupiter.api.BeforeAll;

public class TestBase {

    RegistrationPage registrationPage = new RegistrationPage();
    BirthDate birthDate = TestDataFactory.randomBirthDate();

    @BeforeAll
    static void beforeAll() {
        Configuration.baseUrl = "https://demoqa.com";
        Configuration.browserSize = "1920x1080";
        // Configuration.holdBrowserOpen = true; //
        // Configuration.browser = "chrome"; //
        Configuration.timeout = 10000;
    }

}
