package com.apiTestCases;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.apiStubs.*;
import com.baseApi.ApiBaseTest;
import com.demoblaze.util.ConfigLoader;

import static com.github.tomakehurst.wiremock.client.WireMock.reset;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class OrderAPITest extends ApiBaseTest {
	@BeforeMethod
    public void setupOrderStub() {
        reset();
        OrderAPIStub.setupPlaceOrderStub();
    }

    @Test
    public void testPlaceOrderMock() {
        RestAssured.baseURI = ConfigLoader.get("wiremock.host") + ":" + ConfigLoader.get("wiremock.port");

        given()
            .contentType("application/json")
            .body("{ \"user\": \"demo\", \"cart\": [1], \"payment\": \"COD\" }")
        .when()
            .post(ConfigLoader.get("endpoint.order"))
        .then()
            .statusCode(200)
            .body("message", equalTo("Order placed successfully"))
            .body("orderId", equalTo(1001))
            .log().all();
    }
}
