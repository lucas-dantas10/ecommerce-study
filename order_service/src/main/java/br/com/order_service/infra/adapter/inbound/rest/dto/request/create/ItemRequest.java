package br.com.order_service.infra.adapter.inbound.rest.dto.request.create;

public record ItemRequest(
        String productName,
        Integer quantity,
        Double unitPrice
) {
}
