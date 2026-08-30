package org.example.asserts;

import org.example.pages.MainPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

import io.qameta.allure.Step;

public class MainPageAssert {

    private final MainPage page;

    public MainPageAssert(MainPage page) {
        this.page = page;
    }

    @Step("Проверить отображение товара с индексом")
    public MainPageAssert productIsVisible(int index) {
        page.getProductCards()
                .get(index)
                .shouldBe(visible);

        return this;
    }

    @Step("Проверить отображение кнопки добавления товара с индексом")
    public MainPageAssert addToCartButtonIsVisible(int index) {
        page.getAddToCartButtons()
                .get(index)
                .shouldBe(visible);

        return this;
    }

    @Step("Проверить количество товара с индексом")
    public MainPageAssert quantityContains(int index, String expected) {
        page.getQuantityInputs()
                .get(index)
                .shouldHave(value(expected));

        return this;
    }

    @Step("Проверить отображение кнопки корзины")
    public MainPageAssert cartButtonIsVisible() {
        page.getOpenCartButton()
                .shouldBe(visible);

        return this;
    }

    @Step("Проверить отображение товара с индексом в корзине")
    public MainPageAssert cartItemIsVisible(int index) {
        page.getCartItems()
                .get(index)
                .shouldBe(visible);

        return this;
    }

    @Step("Проверить название товара")
    public MainPageAssert productNameIs(String productId, String expectedName) {
        page.getProductCardById(productId)
                .shouldHave(text(expectedName));

        return this;
    }

    @Step("Проверить цену товара")
    public MainPageAssert productPriceIs(String productId, String expectedPrice) {
        page.getProductCardById(productId)
                .shouldHave(text(expectedPrice));

        return this;
    }

    public MainPage page() {
        return page;
    }

    @Step("Проверить уведомление о принятии заказа в обработку")
    public MainPageAssert orderNotificationIsVisible() {
        page.getToast()
                .shouldHave(text("Заказ принят в обработку"));

        return this;
    }

    @Step("Проверить итоговую стоимость корзины")
    public MainPageAssert totalPriceIs(String expected) {
        page.getTotalPrice()
                .shouldHave(text(expected));

        return this;
    }
}