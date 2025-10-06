package com.example;

import io.micronaut.http.HttpRequest;
import io.micronaut.http.client.HttpClient;
import io.micronaut.http.client.annotation.Client;
import io.micronaut.http.client.exceptions.HttpClientResponseException;
import io.micronaut.runtime.EmbeddedApplication;
import io.micronaut.test.extensions.junit5.annotation.MicronautTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import jakarta.inject.Inject;

@MicronautTest
class DemoSessionTest {

    @Inject
    EmbeddedApplication<?> application;

    @Inject
    @Client("/api")
    HttpClient client;

    @Test
    void testItWorks() {
        Assertions.assertTrue(application.isRunning());
    }

    @Test
    void testSessionController() {
        Assertions.assertThrowsExactly(
            HttpClientResponseException.class, () ->
            client.toBlocking().exchange(HttpRequest.GET("/demo"), DemoController.Data.class),
            "Required argument [Session session] not specified"
        );
    }
}
