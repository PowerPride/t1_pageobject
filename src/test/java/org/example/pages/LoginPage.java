package org.example.pages;

import org.example.asserts.LoginPageAssert;
import org.example.config.TestConfig;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import com.codeborne.selenide.SelenideElement;

import io.qameta.allure.Step;

public class LoginPage {

    private final SelenideElement usernameInput
            = $("#username");

    private final SelenideElement passwordInput
            = $("#password");

    private final SelenideElement loginButton
            = $("button[type='submit']");

    @Step("Открыть страницу авторизации")
    public LoginPage openPage() {
        open(TestConfig.get("base.url") + "/admin");
        return this;
    }

    @Step("Ввести логин")
    public LoginPage enterUsername(String username) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
        return this;
    }

    @Step("Ввести пароль")
    public LoginPage enterPassword() {
        passwordInput.clear();
        passwordInput.sendKeys(TestConfig.get("admin.password"));
        return this;
    }

    @Step("Нажать кнопку входа")
    public LoginPage clickLogin() {
        loginButton.click();
        return this;
    }

    @Step("Авторизоваться в админке")
    public LoginPage login() {
        enterUsername(TestConfig.get("admin.username"));
        enterPassword();
        clickLogin();
        return this;
    }

    public SelenideElement getUsernameInput() {
        return usernameInput;
    }

    public SelenideElement getPasswordInput() {
        return passwordInput;
    }

    public SelenideElement getLoginButton() {
        return loginButton;
    }

    public LoginPageAssert check() {
        return new LoginPageAssert(this);
    }
}
