package org.example.asserts;

import org.example.pages.LoginPage;

import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

public class LoginPageAssert {

    private final LoginPage page;

    public LoginPageAssert(LoginPage page) {
        this.page = page;
    }

    public LoginPageAssert usernameIsVisible() {
        page.getUsernameInput()
                .shouldBe(visible);

        return this;
    }

    public LoginPageAssert passwordIsVisible() {
        page.getPasswordInput()
                .shouldBe(visible);

        return this;
    }

    public LoginPageAssert loginButtonIsVisible() {
        page.getLoginButton()
                .shouldBe(visible);

        return this;
    }

    public LoginPageAssert usernameContains(String expected) {
        page.getUsernameInput()
                .shouldHave(value(expected));

        return this;
    }

    public LoginPageAssert passwordContains(String expected) {
        page.getPasswordInput()
                .shouldHave(value(expected));

        return this;
    }

    public LoginPage page() {
        return page;
    }
}