package br.com.payment_service.application.ports.outbound.event.consumer;


import br.com.payment_service.infra.adapter.outbound.event.dto.consumer.order_created.OrderCreatedDto;

public interface IOrderCreatedConsumer {

    void execute(OrderCreatedDto order);
}
