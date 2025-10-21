package br.com.order_service.infra.adapter.inbound.rest.dto.request.create;

public record CustomerRequest(
        String name,
        String email,
        String address
) {
}
