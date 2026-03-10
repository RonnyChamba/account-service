package com.serviciosrchamba.ec.accountservice.infrastructure.client.dto;


public record ExternalCustomerResponse(Long id, String name, String identification, Boolean status) {
}
