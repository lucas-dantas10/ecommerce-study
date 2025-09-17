package br.com.order_service.infra.adapter.inbound.rest.dto;

public record OrderRequestDto(
        String productName,
        int quantity,
        int unitPrice
) {
}
