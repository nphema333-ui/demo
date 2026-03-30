package com.apiStubs;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

import com.demoblaze.util.ConfigLoader;

public class ProductAPIStub {

    public static void setupProductStub() {
        stubFor(get(urlEqualTo(ConfigLoader.get("endpoint.product")))
            .willReturn(okJson("[{\"id\":1,\"name\":\"iPhone\"},{\"id\":2,\"name\":\"Samsung\"}]")));
    }

    public static void resetProductStub() {
        removeStub(get(urlEqualTo(ConfigLoader.get("endpoint.product"))));
    }
}