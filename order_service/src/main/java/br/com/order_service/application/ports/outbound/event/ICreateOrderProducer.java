package br.com.order_service.application.ports.outbound.event;

import br.com.order_service.infra.adapter.outbound.event.dto.order_created.OrderCreaterDto;

public interface ICreateOrderProducer {

    void execute(OrderCreaterDto order);
}
