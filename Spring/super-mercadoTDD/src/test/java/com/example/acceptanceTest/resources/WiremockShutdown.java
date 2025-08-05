package com.example.acceptanceTest.resources;

import com.github.tomakehurst.wiremock.client.WireMock;

public class WiremockShutdown {

    public static void main(String[] args) {
        WireMock.configureFor("localhost", 8282);
        WireMock.shutdownServer();
    }
}
