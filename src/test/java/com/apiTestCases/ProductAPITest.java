package com.apiTestCases;



import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.apiStubs.ProductAPIStub;
import com.baseApi.ApiBaseTest;
import com.demoblaze.util.ConfigLoader;

import static com.github.tomakehurst.wiremock.client.WireMock.reset;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class ProductAPITest extends ApiBaseTest {

    @BeforeMethod
    public void setupProductStub() {
        reset();
        ProductAPIStub.setupProductStub();
    }

    @Test
    public void testProductsMock() {
        RestAssured.baseURI = ConfigLoader.get("wiremock.host") + ":" + ConfigLoader.get("wiremock.port");

        given()
        .when()
            .get(ConfigLoader.get("endpoint.product"))
        .then()
            .statusCode(200)
            .body("[0].name", equalTo(ConfigLoader.get("expected.product1")))
            .body("[1].name", equalTo(ConfigLoader.get("expected.product2")))
            .log().all();
    }
}
