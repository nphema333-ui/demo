package com.apiTestCases;

import com.baseApi.ApiBaseTest;
import com.demoblaze.util.ConfigLoader;

import io.restassured.RestAssured;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.apiStubs.*;

import static com.github.tomakehurst.wiremock.client.WireMock.reset;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class CartAPITest extends ApiBaseTest {
	 @BeforeMethod
	    public void setupCartStubs() {
	        reset();
	        CartAPIStub.setupAddToCartStub();
	        CartAPIStub.setupViewCartStub();
	        CartAPIStub.setupDeleteCartItemStub();
	    }

	    @Test
	    public void testAddToCartMock() {
	        RestAssured.baseURI = ConfigLoader.get("wiremock.host") + ":" + ConfigLoader.get("wiremock.port");

	        given()
	            .contentType("application/json")
	            .body("{ \"productId\": 1, \"user\": \"demo\" }")
	        .when()
	            .post(ConfigLoader.get("endpoint.cart1"))
	        .then()
	            .statusCode(200)
	            .body("message", equalTo("Product added to cart"))
	            .log().all();
	    }

	    @Test
	    public void testViewCartMock() {
	        RestAssured.baseURI =  ConfigLoader.get("wiremock.host") + ":" + ConfigLoader.get("wiremock.port");

	        given()
	        .when()
	            .get(ConfigLoader.get("endpoint.cart2"))
	        .then()
	            .statusCode(200)
	            .body("[0].name", equalTo(ConfigLoader.get("expected.product1")))
	            .log().all();
	    }

	    @Test
	    public void testDeleteCartMock() {
	        RestAssured.baseURI =  ConfigLoader.get("wiremock.host") + ":" + ConfigLoader.get("wiremock.port");


	        given()
	        .when()
	            .delete(ConfigLoader.get("endpoint.cart3"))
	        .then()
	            .statusCode(200)
	            .body("message", equalTo("Item removed from cart"))
	            .log().all();
	    }

}
