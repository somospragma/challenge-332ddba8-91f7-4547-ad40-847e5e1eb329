package com.company.backend;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.reactive.server.WebTestClient;

@SpringBootTest
class SecuredEndpointTest {
    @Autowired
    private WebTestClient webTestClient;

    @Test
    @WithMockUser(roles = "USER")
    void securedEndpointTest() {
        webTestClient.get()
               .uri("/secured")
               .exchange()
               .expectStatus().isOk()
               .expectBody(String.class).isEqualTo("Secured endpoint accessed");
    }
}