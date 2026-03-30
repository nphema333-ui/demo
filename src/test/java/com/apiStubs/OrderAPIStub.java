package com.apiStubs;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

import com.demoblaze.util.ConfigLoader;

public class OrderAPIStub {
	
	public static void setupPlaceOrderStub() {
        stubFor(post(urlEqualTo(ConfigLoader.get("endpoint.order")))
            .withRequestBody(equalToJson("{ \"user\": \"demo\", \"cart\": [1], \"payment\": \"COD\" }"))
            .willReturn(okJson("{ \"message\": \"Order placed successfully\", \"orderId\": 1001 }")));
    }

}
