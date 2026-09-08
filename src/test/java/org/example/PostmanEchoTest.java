package org.example;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

public class PostmanEchoTest {

    @BeforeAll
    static void setUp() {
        RestAssured.baseURI = "https://postman-echo.com";
    }

    @Test
    public void getRequestReturnsQueryParams() {
        given()
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
        .when()
                .get("/get")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"));
    }

    @Test
    public void postRequestEchoesJsonBody() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("name", "Daniil");
        requestBody.put("lesson", "8");

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
        .when()
                .post("/post")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("json.name", equalTo("Daniil"))
                .body("json.lesson", equalTo("8"))
                .body("data", notNullValue());
    }

    @Test
    public void putRequestEchoesJsonBody() {
        Map<String, String> requestBody = new HashMap<>();
        requestBody.put("id", "42");
        requestBody.put("status", "updated");

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
        .when()
                .put("/put")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("json.id", equalTo("42"))
                .body("json.status", equalTo("updated"));
    }

    @Test
    public void deleteRequestReturnsSuccess() {
        given()
                .queryParam("id", "42")
        .when()
                .delete("/delete")
        .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("args.id", equalTo("42"));
    }
}
