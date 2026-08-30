package org.example.tests;

import org.example.config.TestConfig;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import io.qameta.allure.Step;
import io.qameta.allure.restassured.AllureRestAssured;
import static io.restassured.RestAssured.given;
import io.restassured.response.Response;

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

    @Test
    @DisplayName("Получение списка товаров по апи")
    void getProductsApi() {
        Response response = getProducts();

        checkStatusCode(response, 200);
        checkGoodsField(response);
    }

    @Step("Отправить GET /goods/list")
    private Response getProducts() {
        return given()
                .filter(new AllureRestAssured())
                .queryParam("page", 0)
                .queryParam("size", 20)
                .when()
                .get(TestConfig.get("base.url") + "/goods/list");
    }

    @Step("Проверить код ответа")
    private void checkStatusCode(Response response, int expectedStatus) {
        assertEquals(expectedStatus, response.statusCode());
    }

    @Step("Проверить что ответ содержит поле goods")
    private void checkGoodsField(Response response) {
        assertNotNull(response.jsonPath().get("goods"));
    }
}
