package org.example.tests;

import org.junit.jupiter.api.Test;

public class PageObjectTests extends BaseTest {

    @Test
    void task2_1_buyThreeItems() {
        String productName
                = "Товар для заказа " + System.currentTimeMillis();

        loginPage
                .openPage()
                .login();

        adminPage
                .addProduct(productName, "90");

        String productId
                = adminPage.getProductId(productName);

        mainPage
                .openPage()
                .setQuantity(productId, 3)
                .addToCart(productId)
                .openCart()
                .makeOrder();

        mainPage
                .check()
                .orderNotificationIsVisible();
    }

    @Test
    void task2_2_checkTotalPrice() {
        String firstProductName
                = "Первый товар " + System.currentTimeMillis();

        String secondProductName
                = "Второй товар " + System.currentTimeMillis();

        loginPage
                .openPage()
                .login();

        adminPage
                .addProduct(firstProductName, "80");

        String firstProductId
                = adminPage.getProductId(firstProductName);

        adminPage
                .addProduct(secondProductName, "70");

        String secondProductId
                = adminPage.getProductId(secondProductName);

        mainPage
                .openPage()
                .addToCart(firstProductId)
                .addToCart(secondProductId)
                .openCart();

        mainPage
                .check()
                .totalPriceIs("150");
    }

    @Test
    void task2_3_addProduct() {
        String productName
                = "Товар " + System.currentTimeMillis();

        loginPage
                .openPage()
                .login();

        adminPage
                .addProduct(productName, "90");

        adminPage
                .check()
                .productAddedNotificationIsVisible();
    }

    @Test
    void task2_4_editProduct() {
        String productName
                = "Товар для редактирования " + System.currentTimeMillis();

        String updatedName
                = productName + " обновлён";

        loginPage
                .openPage()
                .login();

        adminPage
                .addProduct(productName, "50");

        String productId
                = adminPage.getProductId(productName);

        adminPage
                .editProduct(productId, updatedName, "70");

        adminPage
                .check()
                .productUpdatedNotificationIsVisible(productId);

        mainPage
                .openPage();

        mainPage
                .check()
                .productNameIs(productId, updatedName)
                .productPriceIs(productId, "70");
    }
}
