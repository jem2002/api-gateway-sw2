package com.gateway;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.springframework.http.MediaType;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class ApiGatewayApplicationTests {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void contextLoads() {
    }

    @Test
    void shouldReturnCustomErrorResponseForNotFound() {
        webTestClient.get().uri("/invalid-route")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isNotFound()
                .expectBody()
                .jsonPath("$.timestamp").exists()
                .jsonPath("$.path").isEqualTo("/invalid-route")
                .jsonPath("$.status").isEqualTo(404)
                .jsonPath("$.error").isEqualTo("Not Found")
                .jsonPath("$.message").isEqualTo("404 NOT_FOUND")
                .jsonPath("$.requestId").exists();
    }

    @Test
    void shouldTriggerRoutingPredicateForP2P() {
        // Since localhost:8081 is not running, it should return 500 Internal Server Error 
        // with our custom JSON error format, because it tries to route and fails.
        // If it didn't route, it would return 404.
        webTestClient.get().uri("/server/1/api/info")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().is5xxServerError()
                .expectBody()
                .jsonPath("$.status").isEqualTo(500)
                .jsonPath("$.path").isEqualTo("/server/1/api/info")
                .jsonPath("$.requestId").exists();
    }
}
