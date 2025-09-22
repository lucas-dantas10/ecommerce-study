package br.com.payment_service.infra.adapter.outbound.event.dto.order_created;

import java.util.List;

public record OrderCreatedDto(
        Long id,
        List<OrderItemDto> items,
        boolean isConfirmed
) {
}
