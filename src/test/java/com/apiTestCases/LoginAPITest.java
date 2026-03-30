package com.apiTestCases;



import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.apiStubs.LoginAPIStub;
import com.baseApi.ApiBaseTest;
import com.demoblaze.util.ConfigLoader;

import static com.github.tomakehurst.wiremock.client.WireMock.reset;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class LoginAPITest extends ApiBaseTest {

    @BeforeMethod
    public void setupLoginStub() {
        reset();
        LoginAPIStub.setupLoginStub();
    }

    @Test
    public void testLoginMock() {
        RestAssured.baseURI = ConfigLoader.get("wiremock.host") + ":" + ConfigLoader.get("wiremock.port");

        given()
            .contentType("application/json")
            .body("{ \"username\": \"demo\", \"password\": \"pass\" }")
        .when()
            .post(ConfigLoader.get("endpoint.login"))
        .then()
            .statusCode(200)
            .body("message", equalTo("Login successful"))
            .body("token", equalTo("abc123"))
            .log().all();
    }
}
