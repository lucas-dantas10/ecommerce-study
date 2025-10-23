package br.com.payment_service.infra.adapter.outbound.event.dto.consumer.order_created;

public record CustomerDto(
      String name,
      String email,
      String address
) {
}
