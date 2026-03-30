package com.apiStubs;

import static com.github.tomakehurst.wiremock.client.WireMock.*;

import com.demoblaze.util.ConfigLoader;

public class LoginAPIStub {

    public static void setupLoginStub() {
        stubFor(post(urlEqualTo(ConfigLoader.get("endpoint.login")))
        	.withRequestBody(equalToJson("{ \"username\": \"" + ConfigLoader.get("api.username") + "\", \"password\": \"" + ConfigLoader.get("api.password") + "\" }"))
            .willReturn(okJson("{ \"message\": \"Login successful\", \"token\": \"abc123\" }")));
    }

    public static void resetLoginStub() {
        removeStub(post(urlEqualTo(ConfigLoader.get("endpoint.login"))));
    }
}