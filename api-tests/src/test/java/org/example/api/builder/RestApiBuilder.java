package org.example.api.builder;

import org.example.config.TestConfig;

import io.qameta.allure.restassured.AllureRestAssured;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class RestApiBuilder {

    public static RequestSpecification request() {
        return given()
                .baseUri(TestConfig.get("base.url"))
                .contentType(ContentType.JSON)
                .filter(new AllureRestAssured());
    }

    public static RequestSpecification authorizedRequest() {
        return request()
                .auth()
                .preemptive()
                .basic(
                        TestConfig.get("admin.username"),
                        TestConfig.get("admin.password")
                );
    }
}