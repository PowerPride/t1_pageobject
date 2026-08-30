package org.example.asserts;

import org.example.pages.LoginPage;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

import io.qameta.allure.Step;

public class LoginPageAssert {

    private final LoginPage page;

    public LoginPageAssert(LoginPage page) {
        this.page = page;
    }

    @Step("Проверить, что поле логина отображается")
    public LoginPageAssert usernameIsVisible() {
        page.getUsernameInput()
                .shouldBe(visible);

        return this;
    }

    @Step("Проверить, что поле пароля отображается")
    public LoginPageAssert passwordIsVisible() {
        page.getPasswordInput()
                .shouldBe(visible);

        return this;
    }

    @Step("Проверить, что кнопка входа отображается")
    public LoginPageAssert loginButtonIsVisible() {
        page.getLoginButton()
                .shouldBe(visible);

        return this;
    }

    @Step("Проверить значение поля логина")
    public LoginPageAssert usernameContains(String expected) {
        page.getUsernameInput()
                .shouldHave(value(expected));

        return this;
    }

    @Step("Проверить значение поля пароля")
    public LoginPageAssert passwordContains(String expected) {
        page.getPasswordInput()
                .shouldHave(value(expected));

        return this;
    }

    public LoginPage page() {
        return page;
    }
}