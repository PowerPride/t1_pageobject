package org.example.tests;

import org.example.config.TestConfig;
import org.example.pages.AdminPage;
import org.example.pages.LoginPage;
import org.example.pages.MainPage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;

import com.codeborne.selenide.Configuration;
import static com.codeborne.selenide.Selenide.closeWebDriver;

public class BaseTest {

    protected MainPage mainPage = new MainPage();
    protected LoginPage loginPage = new LoginPage();
    protected AdminPage adminPage = new AdminPage();

    @BeforeAll
    static void setUp() {
        Configuration.timeout =
                Long.parseLong(TestConfig.get("element.timeout"));
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}