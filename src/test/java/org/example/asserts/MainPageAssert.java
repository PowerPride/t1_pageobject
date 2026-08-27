package org.example.asserts;

import org.example.pages.MainPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

public class MainPageAssert {

    private final MainPage page;

    public MainPageAssert(MainPage page) {
        this.page = page;
    }

    public MainPageAssert productIsVisible(int index) {
        page.getProductCards()
                .get(index)
                .shouldBe(visible);

        return this;
    }

    public MainPageAssert addToCartButtonIsVisible(int index) {
        page.getAddToCartButtons()
                .get(index)
                .shouldBe(visible);

        return this;
    }

    public MainPageAssert quantityContains(int index, String expected) {
        page.getQuantityInputs()
                .get(index)
                .shouldHave(value(expected));

        return this;
    }

    public MainPageAssert cartButtonIsVisible() {
        page.getOpenCartButton()
                .shouldBe(visible);

        return this;
    }

    public MainPageAssert cartItemIsVisible(int index) {
        page.getCartItems()
                .get(index)
                .shouldBe(visible);

        return this;
    }

    public MainPageAssert productNameIs(String productId, String expectedName) {
        page.getProductCardById(productId)
                .shouldHave(text(expectedName));

        return this;
    }

    public MainPageAssert productPriceIs(String productId, String expectedPrice) {
        page.getProductCardById(productId)
                .shouldHave(text(expectedPrice));

        return this;
    }

    public MainPage page() {
        return page;
    }

    public MainPageAssert orderNotificationIsVisible() {
        page.getToast()
                .shouldHave(text("Заказ принят в обработку"));

        return this;
    }

    public MainPageAssert totalPriceIs(String expected) {
        page.getTotalPrice()
                .shouldHave(text(expected));

        return this;
    }
}
