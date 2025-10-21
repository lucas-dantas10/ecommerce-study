package br.com.order_service.infra.adapter.outbound.event.dto.order_created;

public record CustomerDto(
        String name,
        String email,
        String address
) {
}
