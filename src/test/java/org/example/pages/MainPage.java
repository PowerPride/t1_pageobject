package org.example.pages;

import org.example.asserts.MainPageAssert;
import org.example.config.TestConfig;

import com.codeborne.selenide.ElementsCollection;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$$;
import static com.codeborne.selenide.Selenide.open;
import com.codeborne.selenide.SelenideElement;

public class MainPage {

    private final ElementsCollection productCards
            = $$(".product-card");

    private final ElementsCollection addToCartButtons
            = $$(".product-card button[data-action='add-to-cart']");

    private final ElementsCollection quantityInputs
            = $$(".product-card input[id^='q-']");

    private final SelenideElement openCartButton
            = $("#open-cart-btn");

    private final ElementsCollection cartItems
            = $$(".cart-item");

    public MainPage openPage() {
        open(TestConfig.get("base.url"));
        return this;
    }

    public MainPage hoverProduct(int index) {
        productCards.get(index).hover();
        return this;
    }

    public MainPage addToCart(int index) {
        addToCartButtons.get(index).click();
        return this;
    }

    public MainPage setQuantity(int index, int count) {
        quantityInputs.get(index).clear();
        quantityInputs.get(index).sendKeys(String.valueOf(count));
        return this;
    }

    public MainPage openCart() {
        openCartButton.click();
        return this;
    }

    public MainPage removeFromCart(int index) {
        cartItems.get(index)
                .$("[data-action='remove']")
                .click();

        return this;
    }

    public ElementsCollection getProductCards() {
        return productCards;
    }

    public ElementsCollection getAddToCartButtons() {
        return addToCartButtons;
    }

    public ElementsCollection getQuantityInputs() {
        return quantityInputs;
    }

    public SelenideElement getOpenCartButton() {
        return openCartButton;
    }

    public ElementsCollection getCartItems() {
        return cartItems;
    }

    public SelenideElement getProductCardById(String productId) {
        return $(".product-card[data-id='" + productId + "']");
    }

    public MainPageAssert check() {
        return new MainPageAssert(this);
    }

    private final SelenideElement makeOrderButton
            = $("#makeOrder");

    private final SelenideElement toast
            = $("#toast-container");

    public MainPage setQuantity(String productId, int count) {
        SelenideElement product = getProductCardById(productId);

        product.$(".qty-input")
                .clear();

        product.$(".qty-input")
                .sendKeys(String.valueOf(count));

        return this;
    }

    public MainPage addToCart(String productId) {
        SelenideElement addButton
                = getProductCardById(productId)
                        .$("[data-action='add-to-cart']");

        addButton
                .scrollTo()
                .click();

        return this;
    }

    public MainPage makeOrder() {
        makeOrderButton.click();
        return this;
    }

    public SelenideElement getToast() {
        return toast;
    }
    private final SelenideElement totalPrice
            = $("#total-price");

    public SelenideElement getTotalPrice() {
        return totalPrice;
    }

}
