package br.com.payment_service.infra.adapter.outbound.event.dto.producer;

public record ItemDto(
        Long productId,
        Integer quantity
) {
}
