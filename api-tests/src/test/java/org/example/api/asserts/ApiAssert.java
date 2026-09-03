package org.example.api.asserts;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ApiAssert {

    private final Response response;

    public ApiAssert(Response response) {
        this.response = response;
    }

    public static ApiAssert assertThat(Response response) {
        return new ApiAssert(response);
    }

    @Step("Проверить код ответа")
    public ApiAssert statusCodeIs(int expectedStatus) {
        assertEquals(expectedStatus, response.statusCode());
        return this;
    }

    @Step("Проверить наличие поля в ответе")
    public ApiAssert fieldIsNotNull(String field) {
        assertNotNull(response.jsonPath().get(field));
        return this;
    }

    @Step("Проверить значение поля в ответе")
    public ApiAssert fieldEquals(String field, Object expectedValue) {
        assertEquals(expectedValue, response.jsonPath().get(field));
        return this;
    }
}