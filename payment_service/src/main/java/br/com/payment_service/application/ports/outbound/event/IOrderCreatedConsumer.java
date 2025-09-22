package br.com.payment_service.application.ports.outbound.event;


import br.com.payment_service.infra.adapter.outbound.event.dto.order_created.OrderCreatedDto;

public interface IOrderCreatedConsumer {

    void execute(OrderCreatedDto order);
}
