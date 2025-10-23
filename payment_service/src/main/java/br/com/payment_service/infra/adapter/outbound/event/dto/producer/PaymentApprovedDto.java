package br.com.payment_service.infra.adapter.outbound.event.dto.producer;

import java.util.List;

public record PaymentApprovedDto(
        Long paymentId,
        Long orderId,
        List<ItemDto> items
) {
}
