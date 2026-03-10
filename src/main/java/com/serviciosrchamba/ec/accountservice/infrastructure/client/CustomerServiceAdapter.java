package com.serviciosrchamba.ec.accountservice.infrastructure.client;

import com.serviciosrchamba.ec.accountservice.domain.exception.ResourceNotFoundException;
import com.serviciosrchamba.ec.accountservice.domain.repository.CustomerServicePort;
import com.serviciosrchamba.ec.accountservice.infrastructure.client.dto.ExternalCustomerResponse;
import lombok.RequiredArgsConstructor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;
import org.springframework.web.reactive.function.client.WebClient;

@Service
@RequiredArgsConstructor
public class CustomerServiceAdapter implements CustomerServicePort {

    private static final Logger LOGGER = LogManager.getLogger(CustomerServiceAdapter.class);
    private final WebClient.Builder webClient;

    @Value("${app.customer-service.url}")
    private String customerServiceUrl;


    @Override
    public Mono<Boolean> existsCustomer(Long id) {

        LOGGER.info("Checking if customer exists with id: {}", id);
        return webClient.baseUrl(customerServiceUrl).build()
                .get()
                .uri("/api/v1/customers/{id}", id)
                .retrieve()
                .toBodilessEntity()
                .map(response -> response.getStatusCode().is2xxSuccessful())
                .onErrorReturn(false);
    }

    @Override
    public Mono<ExternalCustomerResponse> getCustomerById(Long id) {
        LOGGER.info("Fetching customer details for id: {}", id);
        return webClient.baseUrl(customerServiceUrl).build()
                .get()
                .uri("/api/v1/customers/{id}", id)
                .retrieve()
                .bodyToMono(ExternalCustomerResponse.class)
                .onErrorResume(e -> Mono.error(new ResourceNotFoundException("Customer not found with ID: " + id)));
    }
}
