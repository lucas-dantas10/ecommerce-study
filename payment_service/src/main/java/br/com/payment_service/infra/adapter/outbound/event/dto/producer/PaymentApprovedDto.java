package br.com.payment_service.infra.adapter.outbound.event.dto.producer;

public record PaymentApprovedDto(
        Long id,
        Long orderId,
        double amount
) {
}
