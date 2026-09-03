package org.example.api.tests;

import org.example.api.asserts.ApiAssert;
import org.example.api.basic.BasicProductApi;
import org.example.api.dto.ProductRequest;
import org.example.config.TestConfig;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import io.restassured.response.Response;

public class ProductApiTests {

    private final BasicProductApi productApi = new BasicProductApi();

    @Test
    @DisplayName("Добавление нового товара")
    void addProduct() {
        String name = generateProductName();

        ProductRequest request = new ProductRequest(
                name,
                TestConfig.getDouble("product.price.add")
        );

        Response response = productApi.add(request);

        ApiAssert.assertThat(response)
                .statusCodeIs(200)
                .fieldIsNotNull("data.id")
                .fieldEquals("message", "success");
    }

    @Test
    @DisplayName("Получение товара по ID")
    void getProductById() {
        String name = generateProductName();

        ProductRequest request = new ProductRequest(
                name,
                TestConfig.getDouble("product.price.add")
        );

        Response addResponse = productApi.add(request);

        ApiAssert.assertThat(addResponse)
                .statusCodeIs(200)
                .fieldIsNotNull("data.id");

        Long productId = addResponse.jsonPath().getLong("data.id");

        Response getResponse = productApi.get(productId);

        ApiAssert.assertThat(getResponse)
                .statusCodeIs(200)
                .fieldIsNotNull("id")
                .fieldEquals("name", name);
    }

    private String generateProductName() {
        return TestConfig.get("product.name.default")
                + " API "
                + System.currentTimeMillis();
    }

    @Test
    @Tag("smoke")
    @DisplayName("Получение списка товаров")
    void getProductsList() {
        Response response = productApi.list(
                TestConfig.getInt("api.page"),
                TestConfig.getInt("api.size")
        );

        ApiAssert.assertThat(response)
                .statusCodeIs(200)
                .fieldIsNotNull("goods");
    }

    @Test
    @DisplayName("Редактирование товара")
    void patchProduct() {
        String name = generateProductName();

        ProductRequest addRequest = new ProductRequest(
                name,
                TestConfig.getDouble("product.price.edit.initial")
        );

        Response addResponse = productApi.add(addRequest);

        ApiAssert.assertThat(addResponse)
                .statusCodeIs(200)
                .fieldIsNotNull("data.id");

        Long productId = addResponse.jsonPath().getLong("data.id");

        String updatedName
                = name + " " + TestConfig.get("product.name.updated.suffix");

        ProductRequest patchRequest = new ProductRequest(
                updatedName,
                TestConfig.getDouble("product.price.edit.updated")
        );

        Response patchResponse
                = productApi.patch(productId, patchRequest);

        ApiAssert.assertThat(patchResponse)
                .statusCodeIs(200)
                .fieldEquals("name", updatedName);
    }

    @Test
    @DisplayName("Удаление товара")
    void deleteProduct() {
        String name = generateProductName();

        ProductRequest request = new ProductRequest(
                name,
                TestConfig.getDouble("product.price.add")
        );

        Response addResponse = productApi.add(request);

        ApiAssert.assertThat(addResponse)
                .statusCodeIs(200)
                .fieldIsNotNull("data.id");

        Long productId = addResponse.jsonPath().getLong("data.id");

        Response deleteResponse = productApi.delete(productId);

        ApiAssert.assertThat(deleteResponse)
                .statusCodeIs(200);

        Response getResponse = productApi.get(productId);

        ApiAssert.assertThat(getResponse)
                .statusCodeIs(404);
    }
}
