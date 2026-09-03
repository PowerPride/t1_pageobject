package org.example.api.basic;

import org.example.api.builder.RestApiBuilder;
import org.example.api.dto.ProductRequest;

import io.qameta.allure.Step;
import io.restassured.response.Response;

public class BasicProductApi {

    private static final String GOODS = "/goods";
    private static final String ADD = GOODS + "/add";
    private static final String LIST = GOODS + "/list";
    private static final String BY_ID = GOODS + "/{id}";

    @Step("Добавить новый товар")
    public Response add(ProductRequest request) {
        return RestApiBuilder.authorizedRequest()
                .body(request)
                .post(ADD);
    }

    @Step("Получить товар по ID")
    public Response get(Long id) {
        return RestApiBuilder.authorizedRequest()
                .pathParam("id", id)
                .get(BY_ID);
    }

    @Step("Получить список товаров")
    public Response list(int page, int size) {
        return RestApiBuilder.request()
                .queryParam("page", page)
                .queryParam("size", size)
                .get(LIST);
    }

    @Step("Частично обновить товар")
    public Response patch(Long id, ProductRequest request) {
        return RestApiBuilder.authorizedRequest()
                .pathParam("id", id)
                .body(request)
                .patch(BY_ID);
    }

    @Step("Удалить товар")
    public Response delete(Long id) {
        return RestApiBuilder.authorizedRequest()
                .pathParam("id", id)
                .delete(BY_ID);
    }
}