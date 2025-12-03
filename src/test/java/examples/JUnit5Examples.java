package examples;

import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.*;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class JUnit5Examples {

    @BeforeAll
    public static void beforeAll() {
        System.out.println("Before All");
    }

    @BeforeEach
    void beforeEach() {
        System.out.println("____BEFORE_EACH");
    }



    @Test
    void FirstTest() {
        System.out.println("____FirstTest()");

    }
    @Test
    void SecondTest() {
        System.out.println("____SecondTest()");

    }

    @AfterEach
    void afterEach() {
        System.out.println("____AfterEach()");
    }

    @AfterAll
    static void afterAll() {
        System.out.println("____AfterAll()");
    }




}
