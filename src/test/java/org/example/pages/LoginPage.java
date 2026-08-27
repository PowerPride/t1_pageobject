package org.example.pages;

import org.example.asserts.LoginPageAssert;
import org.example.config.TestConfig;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import com.codeborne.selenide.SelenideElement;

public class LoginPage {

    private final SelenideElement usernameInput =
            $("#username");

    private final SelenideElement passwordInput =
            $("#password");

    private final SelenideElement loginButton =
            $("button[type='submit']");

    public LoginPage openPage() {
        open(TestConfig.get("base.url") + "/admin");
        return this;
    }

    public LoginPage enterUsername(String username) {
        usernameInput.clear();
        usernameInput.sendKeys(username);
        return this;
    }

    public LoginPage enterPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
        return this;
    }

    public LoginPage clickLogin() {
        loginButton.click();
        return this;
    }

    public LoginPage login() {
        enterUsername(TestConfig.get("admin.username"));
        enterPassword(TestConfig.get("admin.password"));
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