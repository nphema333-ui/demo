package com.apiStubs;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

import com.demoblaze.util.ConfigLoader;

public class CartAPIStub {

	public static void setupAddToCartStub() {
        stubFor(post(urlEqualTo(ConfigLoader.get("endpoint.cart1")))
            .withRequestBody(equalToJson("{ \"productId\": 1, \"user\": \"demo\" }"))
            .willReturn(okJson("{ \"message\": \"Product added to cart\" }")));
    }

    public static void setupViewCartStub() {
        stubFor(get(urlEqualTo(ConfigLoader.get("endpoint.cart2")))
            .willReturn(okJson("[{\"productId\":1,\"name\":\"iPhone\",\"quantity\":1}]")));
    }

    public static void setupDeleteCartItemStub() {
        stubFor(delete(urlEqualTo(ConfigLoader.get("endpoint.cart3")))
            .willReturn(okJson("{ \"message\": \"Item removed from cart\" }")));
    }
}
