package org.example.tests;

import org.example.config.TestConfig;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

public class UiTests extends BaseTest {

    @Test
    void task2_1_buyThreeItems() {
        String productName
                = TestConfig.get("product.name.order") + " " + System.currentTimeMillis();

        loginPage
                .openPage()
                .login();

        adminPage
                .addProduct(
                        productName,
                        TestConfig.get("product.price.order")
                );

        String productId
                = adminPage.getProductId(productName);

        mainPage
                .openPage()
                .setQuantity(
                        productId,
                        TestConfig.getInt("product.quantity")
                )
                .addToCart(productId)
                .openCart()
                .makeOrder();

        mainPage
                .check()
                .orderNotificationIsVisible();
    }

    @Test
    void task2_2_checkTotalPrice() {
        long timestamp = System.currentTimeMillis();

        String firstProductName
                = TestConfig.get("product.name.first") + " " + timestamp;

        String secondProductName
                = TestConfig.get("product.name.second") + " " + timestamp;

        loginPage
                .openPage()
                .login();

        adminPage
                .addProduct(
                        firstProductName,
                        TestConfig.get("product.price.first")
                );

        String firstProductId
                = adminPage.getProductId(firstProductName);

        adminPage
                .addProduct(
                        secondProductName,
                        TestConfig.get("product.price.second")
                );

        String secondProductId
                = adminPage.getProductId(secondProductName);

        mainPage
                .openPage()
                .addToCart(firstProductId)
                .addToCart(secondProductId)
                .openCart();

        mainPage
                .check()
                .totalPriceIs(TestConfig.get("cart.total"));
    }

    @Test
    @Tag("smoke")
    void task2_3_addProduct() {
        String productName
                = TestConfig.get("product.name.default") + " " + System.currentTimeMillis();

        loginPage
                .openPage()
                .login();

        adminPage
                .addProduct(
                        productName,
                        TestConfig.get("product.price.add")
                );

        adminPage
                .check()
                .productAddedNotificationIsVisible();
    }

    @Test
    void task2_4_editProduct() {
        String productName
                = TestConfig.get("product.name.edit") + " " + System.currentTimeMillis();

        String updatedName
                = productName + " " + TestConfig.get("product.name.updated.suffix");

        loginPage
                .openPage()
                .login();

        adminPage
                .addProduct(
                        productName,
                        TestConfig.get("product.price.edit.initial")
                );

        String productId
                = adminPage.getProductId(productName);

        adminPage
                .editProduct(
                        productId,
                        updatedName,
                        TestConfig.get("product.price.edit.updated")
                );

        adminPage
                .check()
                .productUpdatedNotificationIsVisible(productId);

        mainPage
                .openPage();

        mainPage
                .check()
                .productNameIs(productId, updatedName)
                .productPriceIs(
                        productId,
                        TestConfig.get("product.price.edit.updated")
                );
    }
}
