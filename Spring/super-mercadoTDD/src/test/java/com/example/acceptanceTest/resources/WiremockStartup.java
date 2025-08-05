package com.example.acceptanceTest.resources;

import com.github.tomakehurst.wiremock.WireMockServer;
import com.github.tomakehurst.wiremock.client.WireMock;
import com.github.tomakehurst.wiremock.core.WireMockConfiguration;
import org.springframework.http.HttpStatus;

public class WiremockStartup {
    private static final WireMockServer WIRE_MOCK_SERVER = new WireMockServer(
            new WireMockConfiguration().port(8282).usingFilesUnderClasspath("src/test/java/com/example/acceptanceTest/resources")
    );

    public static void main(String[] args) {
        WIRE_MOCK_SERVER.start();
        WireMock.configureFor("localhost", 8282);
        //Ofertas
        WireMock.stubFor(
                WireMock.get(
                                WireMock.urlEqualTo("/api/ofertas"))
                        .willReturn(WireMock.aResponse().withBodyFile("responseOfertas.json")
                                .withHeader("Content-Type", "application/json")
                                .withStatus(HttpStatus.OK.value())));
        //Mock producto id 1
        WireMock.stubFor(
                WireMock.get(
                                WireMock.urlEqualTo("/api/productos/1"))
                        .willReturn(WireMock.aResponse().withBodyFile("responseProductosAzucar.json")
                                .withHeader("Content-Type", "application/json")
                                .withStatus(HttpStatus.OK.value())));
        WireMock.stubFor(
                WireMock.get(
                                WireMock.urlEqualTo("/api/productos/2"))
                        .willReturn(WireMock.aResponse().withBodyFile("responseProductosDesodorante.json")
                                .withHeader("Content-Type", "application/json")
                                .withStatus(HttpStatus.OK.value())));
    }
}
