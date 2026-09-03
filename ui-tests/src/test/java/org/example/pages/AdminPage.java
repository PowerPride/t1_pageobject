package org.example.pages;

import org.example.asserts.AdminPageAssert;
import org.example.config.TestConfig;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;
import com.codeborne.selenide.SelenideElement;

import io.qameta.allure.Step;

public class AdminPage {

    private final SelenideElement nameInput
            = $("#n-name");

    private final SelenideElement priceInput
            = $("#n-price");

    private final SelenideElement addButton
            = $("#add-btn");

    private final SelenideElement toast
            = $("#toast-container");

    @Step("Открыть страницу администрирования")
    public AdminPage openPage() {
        open(TestConfig.get("base.url") + "/admin");
        return this;
    }

    @Step("Ввести название товара")
    public AdminPage enterName(String name) {
        nameInput.clear();
        nameInput.sendKeys(name);
        return this;
    }

    @Step("Ввести цену товара")
    public AdminPage enterPrice(String price) {
        priceInput.clear();
        priceInput.sendKeys(price);
        return this;
    }

    @Step("Нажать кнопку создания товара")
    public AdminPage clickAdd() {
        addButton.click();
        return this;
    }

    @Step("Добавить товар с ценой")
    public AdminPage addProduct(String name, String price) {
        enterName(name);
        enterPrice(price);
        clickAdd();
        return this;
    }

    @Step("Получить id товара")
    public String getProductId(String productName) {
        return $("input[value='" + productName + "']")
                .getAttribute("id")
                .replace("nm-", "");
    }

    @Step("Отредактировать товар название и цену")
    public AdminPage editProduct(String productId, String name, String price) {
        $("#nm-" + productId).clear();
        $("#nm-" + productId).sendKeys(name);

        $("#pr-" + productId).clear();
        $("#pr-" + productId).sendKeys(price);

        $("button[data-action='update'][data-id='" + productId + "']")
                .click();

        return this;
    }

    public SelenideElement getNameInput() {
        return nameInput;
    }

    public SelenideElement getPriceInput() {
        return priceInput;
    }

    public SelenideElement getAddButton() {
        return addButton;
    }

    public SelenideElement getToast() {
        return toast;
    }

    public AdminPageAssert check() {
        return new AdminPageAssert(this);
    }

}