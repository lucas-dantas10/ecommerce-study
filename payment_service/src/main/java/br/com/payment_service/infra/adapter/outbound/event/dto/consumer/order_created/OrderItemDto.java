package br.com.payment_service.infra.adapter.outbound.event.dto.consumer.order_created;

public record OrderItemDto(
        Long id,
        String product,
        int quantity,
        double price
) {
    public double getTotal() {
        return quantity * price;
    }
}
