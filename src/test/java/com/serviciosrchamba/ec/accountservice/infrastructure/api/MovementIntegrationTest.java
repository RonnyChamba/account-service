package com.serviciosrchamba.ec.accountservice.infrastructure.api;

import com.serviciosrchamba.ec.accountservice.domain.repository.MessageProducerPort;
import com.serviciosrchamba.ec.accountservice.infrastructure.model.MovementRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.boot.webtestclient.autoconfigure.AutoConfigureWebTestClient;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.reactive.server.WebTestClient;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import org.springframework.test.context.bean.override.mockito.MockitoBean;

@Testcontainers
@ActiveProfiles("test")
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureWebTestClient
class MovementIntegrationTest {

    // 1. Definimos el contenedor de Postgres
    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine");

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private MessageProducerPort messageProducerPort;

    @Test
    void shouldCreateMovementAndReturnStatusOk() {
        MovementRequest request = new MovementRequest();
        request.setAccountNumber("585545");
        request.setType(MovementRequest.TypeEnum.DEPOSITO);
        request.setAmount(500.0);

        // WHEN: Llamamos al endpoint
        webTestClient.post()
                .uri("/api/v1/movements")
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(request)
                .exchange()
                // THEN: Verificamos la respuesta
                .expectStatus().isCreated()
                .expectBody()
                .jsonPath("$.accountNumber").isEqualTo("585545")
                .jsonPath("$.type").isEqualTo("DEPOSITO")
                .jsonPath("$.balance").isEqualTo(1500.0);
    }
}
