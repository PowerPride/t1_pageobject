package org.example.asserts;

import org.example.pages.AdminPage;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Condition.value;
import static com.codeborne.selenide.Condition.visible;

public class AdminPageAssert {

    private final AdminPage page;

    public AdminPageAssert(AdminPage page) {
        this.page = page;
    }

    public AdminPageAssert nameInputIsVisible() {
        page.getNameInput().shouldBe(visible);
        return this;
    }

    public AdminPageAssert priceInputIsVisible() {
        page.getPriceInput().shouldBe(visible);
        return this;
    }

    public AdminPageAssert addButtonIsVisible() {
        page.getAddButton().shouldBe(visible);
        return this;
    }

    public AdminPageAssert nameContains(String expected) {
        page.getNameInput().shouldHave(value(expected));
        return this;
    }

    public AdminPageAssert priceContains(String expected) {
        page.getPriceInput().shouldHave(value(expected));
        return this;
    }

    public AdminPageAssert productAddedNotificationIsVisible() {
        page.getToast()
                .shouldHave(text("Товар успешно добавлен!"));

        return this;
    }

    public AdminPageAssert productUpdatedNotificationIsVisible(String productId) {
        page.getToast()
                .shouldHave(text("Товар #" + productId + " обновлен"));

        return this;
    }

    public AdminPage page() {
        return page;
    }
    
}
