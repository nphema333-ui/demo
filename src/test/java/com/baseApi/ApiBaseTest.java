package com.baseApi;

import com.demoblaze.util.ConfigLoader;
import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import static com.github.tomakehurst.wiremock.core.WireMockConfiguration.options;

public class ApiBaseTest {
    protected static WireMockServer wireMockServer;

    @BeforeClass
    public void startWireMockServer() {
    	 int port = Integer.parseInt(ConfigLoader.get("wiremock.port"));
        wireMockServer = new WireMockServer(options().port(port)); 
        wireMockServer.start();
        WireMock.configureFor("localhost", port);
    }

    @AfterClass
    public void stopWireMockServer() {
        if (wireMockServer != null) {
            wireMockServer.stop();
        }
    }
}
