package br.com.payment_service.infra.adapter.outbound.event.dto.consumer.order_created;

import java.util.List;

public record OrderCreatedDto(
        Long id,
        String currency,
        CustomerDto customer,
        List<OrderItemDto> items
) {
    public Double getTotalPrice() {
        return items.stream().mapToDouble(OrderItemDto::getTotal).sum();
    }
}
