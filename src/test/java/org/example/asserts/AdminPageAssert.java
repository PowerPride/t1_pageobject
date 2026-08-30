package org.example.asserts;

import org.example.pages.AdminPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

import io.qameta.allure.Step;

public class AdminPageAssert {

    private final AdminPage page;

    public AdminPageAssert(AdminPage page) {
        this.page = page;
    }

    @Step("Проверить, что поле названия товара отображается")
    public AdminPageAssert nameInputIsVisible() {
        page.getNameInput().shouldBe(visible);
        return this;
    }

    @Step("Проверить, что поле цены товара отображается")
    public AdminPageAssert priceInputIsVisible() {
        page.getPriceInput().shouldBe(visible);
        return this;
    }

    @Step("Проверить, что кнопка добавления товара отображается")
    public AdminPageAssert addButtonIsVisible() {
        page.getAddButton().shouldBe(visible);
        return this;
    }

    @Step("Проверить название товара")
    public AdminPageAssert nameContains(String expected) {
        page.getNameInput().shouldHave(value(expected));
        return this;
    }

    @Step("Проверить цену товара")
    public AdminPageAssert priceContains(String expected) {
        page.getPriceInput().shouldHave(value(expected));
        return this;
    }

    @Step("Проверить уведомление об успешном добавлении товара")
    public AdminPageAssert productAddedNotificationIsVisible() {
        page.getToast()
                .shouldHave(text("Товар успешно добавлен!"));

        return this;
    }

    @Step("Проверить уведомление об успешном обновлении товара")
    public AdminPageAssert productUpdatedNotificationIsVisible(String productId) {
        page.getToast()
                .shouldHave(text("Товар #" + productId + " обновлен"));

        return this;
    }

    public AdminPage page() {
        return page;
    }

}